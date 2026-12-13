package com.example.hideandseek;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.drawable.Drawable;

/** نقاشی‌های بازی در یک بوم ۱۰۰×۱۰۰ : مکان‌ها 0..8 ، آدم‌ها 100..109 ، خطا 200 */
public class Art extends Drawable {
    private final int id;
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private Canvas c;

    Art(int id) { this.id = id; }

    private void rect(int color, float l, float t, float r, float b, float round) {
        p.setColor(color);
        c.drawRoundRect(l, t, r, b, round, round, p);
    }

    private void circle(int color, float x, float y, float r) {
        p.setColor(color);
        c.drawCircle(x, y, r, p);
    }

    private void poly(int color, float... v) {
        Path path = new Path();
        path.moveTo(v[0], v[1]);
        for (int i = 2; i < v.length; i += 2) path.lineTo(v[i], v[i + 1]);
        path.close();
        p.setColor(color);
        c.drawPath(path, p);
    }

    @Override
    public void draw(Canvas canvas) {
        c = canvas;
        c.save();
        c.translate(getBounds().left, getBounds().top);
        c.scale(getBounds().width() / 100f, getBounds().height() / 100f);
        rect(id == 200 ? 0xFFFECACA : 0xFFE0F2FE, 3, 3, 97, 97, 18);
        if (id >= 100 && id < 200) person(id - 100);
        else place(id);
        c.restore();
    }

    private void place(int n) {
        switch (n) {
            case 0: // درخت
                rect(0xFF92400E, 44, 55, 56, 88, 3);
                circle(0xFF16A34A, 50, 32, 22);
                circle(0xFF16A34A, 33, 47, 18);
                circle(0xFF16A34A, 67, 47, 18);
                circle(0xFF4ADE80, 43, 27, 8);
                break;
            case 1: // خانه
                rect(0xFFFDE68A, 24, 46, 76, 86, 2);
                poly(0xFFDC2626, 15, 50, 50, 16, 85, 50);
                rect(0xFF92400E, 43, 62, 57, 86, 3);
                rect(0xFF38BDF8, 29, 55, 40, 66, 2);
                rect(0xFF38BDF8, 60, 55, 71, 66, 2);
                break;
            case 2: // سنگ
                poly(0xFF78716C, 14, 80, 24, 48, 45, 30, 70, 38, 87, 62, 84, 80);
                poly(0xFFA8A29E, 24, 48, 45, 30, 70, 38, 50, 52);
                break;
            case 3: // ماشین
                rect(0xFFEF4444, 28, 30, 72, 56, 12);
                rect(0xFFBAE6FD, 34, 36, 66, 50, 4);
                rect(0xFFEF4444, 12, 50, 88, 72, 10);
                circle(0xFF1F2937, 30, 73, 10);
                circle(0xFF1F2937, 70, 73, 10);
                circle(0xFFFDE047, 82, 58, 4);
                break;
            case 4: // کاج
                rect(0xFF92400E, 45, 72, 55, 90, 2);
                poly(0xFF166534, 20, 76, 50, 40, 80, 76);
                poly(0xFF15803D, 25, 58, 50, 24, 75, 58);
                poly(0xFF16A34A, 31, 40, 50, 11, 69, 40);
                break;
            case 5: // بشکه
                rect(0xFF2563EB, 27, 18, 73, 86, 12);
                rect(0xFF1E3A8A, 25, 33, 75, 39, 2);
                rect(0xFF1E3A8A, 25, 64, 75, 70, 2);
                break;
            case 6: // چادر
                poly(0xFFF97316, 10, 82, 50, 20, 90, 82);
                poly(0xFF7C2D12, 35, 82, 50, 46, 65, 82);
                break;
            case 7: // در
                rect(0xFF78350F, 25, 12, 75, 90, 5);
                rect(0xFFB45309, 31, 18, 69, 46, 3);
                rect(0xFFB45309, 31, 54, 69, 84, 3);
                circle(0xFFFDE047, 64, 52, 4);
                break;
            case 8: // گلدان
                circle(0xFF22C55E, 34, 40, 14);
                circle(0xFF16A34A, 50, 29, 17);
                circle(0xFF22C55E, 66, 42, 14);
                poly(0xFFC2410C, 30, 56, 70, 56, 63, 88, 37, 88);
                rect(0xFFEA580C, 27, 50, 73, 60, 3);
                break;
            default: // ضربدر
                p.setStrokeWidth(12);
                p.setStrokeCap(Paint.Cap.ROUND);
                p.setColor(0xFFDC2626);
                c.drawLine(30, 30, 70, 70, p);
                c.drawLine(70, 30, 30, 70, p);
        }
    }

    private void person(int n) {
        int[] hair = {0xFF3F2A1D, 0xFF1F2937, 0xFF5B3A1E, 0xFF3F2A1D, 0xFFD1D5DB,
                0xFFE5E7EB, 0xFF27160C, 0xFFFACC15, 0xFF111827, 0xFFC2410C};
        int[] shirt = {0xFF2563EB, 0xFFDB2777, 0xFF7C3AED, 0xFF16A34A, 0xFF475569,
                0xFF9333EA, 0xFF0F766E, 0xFFE11D48, 0xFFD97706, 0xFF0891B2};
        boolean female = n == 1 || n == 2 || n == 5 || n == 7 || n == 9;
        rect(shirt[n], 22, 72, 78, 97, 18);
        if (female) rect(hair[n], 22, 18, 78, 78, 24);
        if (n == 5) circle(hair[n], 50, 17, 11); // گوجه مادربزرگ
        circle(hair[n], 50, 42, 27);
        circle(0xFFFFD7A8, 50, 50, 23);
        rect(hair[n], 29, 24, 71, 36, 8);
        if (n == 8) for (int x = 30; x <= 70; x += 10) circle(hair[n], x, 25, 8); // فرفری
        if (n == 4) rect(0xFFFFD7A8, 37, 20, 63, 34, 10); // طاسی پدربزرگ
        if (n == 6) rect(hair[n], 33, 57, 67, 77, 14); // ریش
        circle(0xFF111827, 41, 49, 3.2f);
        circle(0xFF111827, 59, 49, 3.2f);
        rect(0xFFB91C1C, 43, 61, 57, 65, 2);
        if (n == 4 || n == 5) { // عینک
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(2);
            circle(0xFF374151, 41, 49, 7);
            circle(0xFF374151, 59, 49, 7);
            p.setStyle(Paint.Style.FILL);
        }
    }

    @Override public void setAlpha(int alpha) { p.setAlpha(alpha); }
    @Override public void setColorFilter(ColorFilter filter) { p.setColorFilter(filter); }
    @Override public int getOpacity() { return PixelFormat.TRANSLUCENT; }
}
