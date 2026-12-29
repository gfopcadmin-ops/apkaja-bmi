package com.apkaja.bmi;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Kalkulator BMI & Kalori - APK Aja (com.apkaja.bmi)
 * Offline: BMI (kategori Asia-Pasifik), rentang berat sehat, berat badan ideal (Broca),
 * BMR (Mifflin-St Jeor), TDEE (5 tingkat aktivitas), dan target kalori harian.
 * Tanpa iklan, tanpa izin, tanpa internet.
 */
public class MainActivity extends Activity {

    private static final int BG = 0xFF0B1622;
    private static final int CARD = 0xFF152838;
    private static final int ACCENT = 0xFF35C29A;
    private static final int GOLD = 0xFFE9C46A;
    private static final int TEXT = 0xFFF2F7F4;
    private static final int MUTED = 0xFF8FA79C;
    private static final int DARK = 0xFF06231A;

    private static final String[] ACT_NAMES = {"Jarang", "Ringan", "Sedang", "Berat", "Sangat"};
    private static final double[] ACT_FACTORS = {1.2, 1.375, 1.55, 1.725, 1.9};
    private static final String[] ACT_FACTOR_TXT = {"1,2", "1,375", "1,55", "1,725", "1,9"};
    private static final String[] ACT_DESC = {
            "Jarang olahraga (x1,2) - kerja kantor, banyak duduk",
            "Olahraga ringan 1-3x/minggu (x1,375)",
            "Olahraga sedang 3-5x/minggu (x1,55)",
            "Olahraga berat 6-7x/minggu (x1,725)",
            "Sangat berat / kerja fisik berat (x1,9)"
    };

    private final DecimalFormat f0 = df("0");
    private final DecimalFormat f1 = df("#,##0.0");
    private final DecimalFormat f2 = df("#,##0.00");

    private SharedPreferences prefs;
    private boolean pria = true;
    private int actIdx = 2;
    private EditText inAge, inH, inW;
    private TextView btnPria, btnWanita, tvActDesc, tvBig, tvDetail;
    private final TextView[] actBtn = new TextView[5];

    private static DecimalFormat df(String pattern) {
        DecimalFormatSymbols s = new DecimalFormatSymbols(new Locale("id", "ID"));
        s.setGroupingSeparator('.');
        s.setDecimalSeparator(',');
        return new DecimalFormat(pattern, s);
    }

    private int dp(float v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    private GradientDrawable round(int fill, int stroke, float radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(fill);
        g.setCornerRadius(dp(radiusDp));
        if (stroke != 0) g.setStroke(dp(1.2f), stroke);
        return g;
    }

    private TextView label(String s, int color, float size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private EditText num(String hint, String value, float weight) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setText(value);
        e.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        e.setTextColor(TEXT);
        e.setHintTextColor(0xFF6B8579);
        e.setTextSize(17);
        e.setGravity(Gravity.CENTER);
        e.setSingleLine(true);
        e.setBackground(round(0xFF0D2230, 0x3335C29A, 12));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(50), weight);
        lp.leftMargin = dp(3);
        lp.rightMargin = dp(3);
        e.setLayoutParams(lp);
        return e;
    }

    private TextView chip(String s) {
        TextView t = label(s, TEXT, 13, true);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(4), dp(10), dp(4), dp(10));
        t.setClickable(true);
        return t;
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("bmi", MODE_PRIVATE);
        pria = prefs.getBoolean("pria", true);
        actIdx = prefs.getInt("act", 2);
        if (actIdx < 0 || actIdx > 4) actIdx = 2;

        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(BG);
        sv.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(28), dp(20), dp(24));
        sv.addView(root);

        root.addView(label("Kalkulator BMI & Kalori", GOLD, 23, true));
        root.addView(label("BMI \u2022 berat ideal \u2022 BMR \u2022 TDEE \u2014 offline, tanpa iklan, tanpa izin", MUTED, 12, false));

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(round(CARD, 0, 22));
        card.setPadding(dp(16), dp(16), dp(16), dp(16));
        LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        clp.topMargin = dp(18);
        root.addView(card, clp);

        card.addView(label("Jenis kelamin", TEXT, 15, true));
        LinearLayout rowSex = new LinearLayout(this);
        rowSex.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rlp.topMargin = dp(8);
        card.addView(rowSex, rlp);
        btnPria = chip("Pria");
        btnWanita = chip("Wanita");
        LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
        slp.rightMargin = dp(4);
        rowSex.addView(btnPria, slp);
        LinearLayout.LayoutParams slp2 = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
        slp2.leftMargin = dp(4);
        rowSex.addView(btnWanita, slp2);
        btnPria.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { pria = true; paintSex(); }
        });
        btnWanita.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { pria = false; paintSex(); }
        });
        paintSex();

        TextView lbl2 = label("Umur (th), tinggi (cm), berat (kg)", TEXT, 15, true);
        LinearLayout.LayoutParams l2lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        l2lp.topMargin = dp(16);
        card.addView(lbl2, l2lp);
        LinearLayout rowNum = new LinearLayout(this);
        rowNum.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        nlp.topMargin = dp(8);
        card.addView(rowNum, nlp);
        inAge = num("Umur", prefs.getString("age", ""), 1);
        inH = num("Tinggi", prefs.getString("h", ""), 1);
        inW = num("Berat", prefs.getString("w", ""), 1);
        rowNum.addView(inAge);
        rowNum.addView(inH);
        rowNum.addView(inW);

        TextView lbl3 = label("Aktivitas harian", TEXT, 15, true);
        LinearLayout.LayoutParams l3lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        l3lp.topMargin = dp(16);
        card.addView(lbl3, l3lp);
        LinearLayout rowAct = new LinearLayout(this);
        rowAct.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams alp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        alp.topMargin = dp(8);
        card.addView(rowAct, alp);
        for (int i = 0; i < 5; i++) {
            final int idx = i;
            actBtn[i] = label(ACT_NAMES[i], TEXT, 11, true);
            actBtn[i].setGravity(Gravity.CENTER);
            actBtn[i].setPadding(dp(1), dp(10), dp(1), dp(10));
            actBtn[i].setClickable(true);
            LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
            blp.leftMargin = dp(2);
            blp.rightMargin = dp(2);
            rowAct.addView(actBtn[i], blp);
            actBtn[i].setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { actIdx = idx; paintAct(); }
            });
        }
        tvActDesc = label("", MUTED, 12, false);
        LinearLayout.LayoutParams dlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dlp.topMargin = dp(8);
        card.addView(tvActDesc, dlp);
        paintAct();

        TextView btn = label("Hitung BMI & Kalori", DARK, 17, true);
        btn.setGravity(Gravity.CENTER);
        btn.setBackground(round(ACCENT, 0, 16));
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        blp.topMargin = dp(18);
        card.addView(btn, blp);
        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { hitung(); }
        });

        LinearLayout res = new LinearLayout(this);
        res.setOrientation(LinearLayout.VERTICAL);
        res.setBackground(round(0xFF0D2230, 0x5535C29A, 22));
        res.setPadding(dp(16), dp(16), dp(16), dp(16));
        LinearLayout.LayoutParams rlp2 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rlp2.topMargin = dp(16);
        root.addView(res, rlp2);
        res.addView(label("Hasil", GOLD, 12, true));
        tvBig = label("\u2014", TEXT, 20, true);
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tlp.topMargin = dp(4);
        res.addView(tvBig, tlp);
        tvDetail = label("Isi umur, tinggi, dan berat lalu tekan tombol Hitung.", MUTED, 14, false);
        tvDetail.setLineSpacing(dp(3), 1f);
        LinearLayout.LayoutParams tdlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tdlp.topMargin = dp(8);
        res.addView(tvDetail, tdlp);

        LinearLayout note = new LinearLayout(this);
        note.setOrientation(LinearLayout.VERTICAL);
        note.setBackground(round(CARD, 0, 18));
        note.setPadding(dp(16), dp(14), dp(16), dp(14));
        LinearLayout.LayoutParams nlp2 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        nlp2.topMargin = dp(14);
        root.addView(note, nlp2);
        note.addView(label("Cara menghitung", TEXT, 14, true));
        TextView n1 = label("\u2022 BMI = berat (kg) \u00f7 tinggi (m)\u00b2. Kategori Asia-Pasifik: <18,5 kurang; 18,5\u201322,9 ideal; 23\u201324,9 kelebihan; 25\u201329,9 obesitas I; \u226530 obesitas II.\n"
                + "\u2022 Berat ideal (Broca): (tinggi \u2212 100) \u2212 10% untuk pria, \u2212 15% untuk wanita.\n"
                + "\u2022 BMR Mifflin-St Jeor: pria 10B + 6,25T \u2212 5U + 5; wanita 10B + 6,25T \u2212 5U \u2212 161.\n"
                + "\u2022 TDEE = BMR \u00d7 faktor aktivitas. Target turun = TDEE \u2212 500 kkal (sekitar 0,5 kg/minggu).", MUTED, 13, false);
        n1.setLineSpacing(dp(3), 1f);
        LinearLayout.LayoutParams n1lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        n1lp.topMargin = dp(6);
        note.addView(n1, n1lp);
        TextView dis = label("Hasil ini perkiraan untuk edukasi, bukan diagnosis medis. Konsultasikan ke dokter atau ahli gizi untuk program diet dan olahraga.", 0xFFB8C7BF, 12, false);
        LinearLayout.LayoutParams dislp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dislp.topMargin = dp(8);
        note.addView(dis, dislp);

        TextView footer = label("APK Aja \u2022 apkaja.com \u2022 v1.0.0", 0xFF56706A, 11, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams flp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        flp.topMargin = dp(18);
        root.addView(footer, flp);

        setContentView(sv);

        if (prefs.getString("w", "").length() > 0 && prefs.getString("h", "").length() > 0) hitung();
    }

    private void paintSex() {
        btnPria.setBackground(round(pria ? ACCENT : 0xFF0D2230, pria ? 0 : 0x3335C29A, 12));
        btnPria.setTextColor(pria ? DARK : TEXT);
        btnWanita.setBackground(round(!pria ? ACCENT : 0xFF0D2230, !pria ? 0 : 0x3335C29A, 12));
        btnWanita.setTextColor(!pria ? DARK : TEXT);
    }

    private void paintAct() {
        for (int i = 0; i < 5; i++) {
            boolean on = (i == actIdx);
            actBtn[i].setBackground(round(on ? ACCENT : 0xFF0D2230, on ? 0 : 0x3335C29A, 10));
            actBtn[i].setTextColor(on ? DARK : TEXT);
        }
        tvActDesc.setText(ACT_DESC[actIdx]);
    }

    private static double parse(String s) {
        return Double.parseDouble(s.trim().replace(',', '.'));
    }

    private void hitung() {
        String sa = inAge.getText().toString().trim();
        String sh = inH.getText().toString().trim();
        String sw = inW.getText().toString().trim();
        if (sa.isEmpty() || sh.isEmpty() || sw.isEmpty()) {
            showError("Lengkapi umur, tinggi (cm), dan berat (kg) dulu.");
            return;
        }
        double age, h, w;
        try {
            age = parse(sa);
            h = parse(sh);
            w = parse(sw);
        } catch (NumberFormatException e) {
            showError("Masukkan angka saja, tanpa huruf atau tanda baca. Contoh: 170 atau 65,5.");
            return;
        }
        if (age < 10 || age > 100) {
            showError("Umur sebaiknya 10\u2013100 tahun. Rumus Mifflin-St Jeor ditujukan untuk dewasa.");
            return;
        }
        if (h < 100 || h > 230) {
            showError("Tinggi badan sebaiknya 100\u2013230 cm. Contoh: 170.");
            return;
        }
        if (w < 25 || w > 300) {
            showError("Berat badan sebaiknya 25\u2013300 kg. Contoh: 65 atau 65,5.");
            return;
        }
        prefs.edit().putString("age", sa).putString("h", sh).putString("w", sw)
                .putBoolean("pria", pria).putInt("act", actIdx).apply();

        double hm = h / 100.0;
        double bmi = w / (hm * hm);
        String kat;
        if (bmi < 18.5) kat = "Kurang berat badan";
        else if (bmi < 23.0) kat = "Ideal (normal)";
        else if (bmi < 25.0) kat = "Kelebihan berat badan";
        else if (bmi < 30.0) kat = "Obesitas I";
        else kat = "Obesitas II";

        double lowW = 18.5 * hm * hm;
        double highW = 22.9 * hm * hm;
        double bbi = (h - 100.0) * (pria ? 0.90 : 0.85);
        if (bbi < 0) bbi = 0;
        double bmr = 10.0 * w + 6.25 * h - 5.0 * age + (pria ? 5.0 : -161.0);
        double tdee = bmr * ACT_FACTORS[actIdx];
        double cut = Math.max(1000.0, tdee - 500.0);
        double gain = tdee + 300.0;

        tvBig.setText("BMI " + f1.format(bmi) + " \u2014 " + kat);
        StringBuilder sb = new StringBuilder();
        sb.append("Rentang berat sehat (BMI 18,5\u201322,9): ").append(f1.format(lowW)).append("\u2013").append(f1.format(highW)).append(" kg\n");
        if (h > 100) {
            sb.append("Berat badan ideal (Broca, ").append(pria ? "pria" : "wanita").append("): ").append(f1.format(bbi)).append(" kg\n");
        } else {
            sb.append("Berat badan ideal (Broca): rumus ini hanya berlaku bila tinggi > 100 cm\n");
        }
        sb.append("BMR (Mifflin-St Jeor): ").append(f0.format(bmr)).append(" kkal/hari\n");
        sb.append("TDEE (").append(ACT_NAMES[actIdx].toLowerCase(Locale.ROOT)).append(", x").append(ACT_FACTOR_TXT[actIdx]).append("): ").append(f0.format(tdee)).append(" kkal/hari\n");
        sb.append("Target kalori:\n");
        sb.append("\u2022 Turun berat (\u2212500 kkal): ").append(f0.format(cut)).append(" kkal/hari \u2014 sekitar 0,5 kg/minggu\n");
        sb.append("\u2022 Jaga berat: ").append(f0.format(tdee)).append(" kkal/hari\n");
        sb.append("\u2022 Naik berat (+300 kkal): ").append(f0.format(gain)).append(" kkal/hari");
        tvDetail.setText(sb.toString());
    }

    private void showError(String msg) {
        tvBig.setText("Periksa isian");
        tvDetail.setText(msg);
    }
}