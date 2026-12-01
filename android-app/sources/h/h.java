package h;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f1073f = {"#A78BFA", "#62D8F3", "#3FD07A", "#FF8A8A"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f1074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f1075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f1076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1078e;

    public h(Activity activity, int i2) {
        t.e.e(activity, "context");
        int iC = g0.c(activity, i2);
        TextView textView = new TextView(activity);
        textView.setGravity(17);
        textView.setTextSize(i2 * 0.38f);
        textView.setTextColor(Color.parseColor("#FFFFFFFF"));
        textView.setLayoutParams(new FrameLayout.LayoutParams(iC, iC));
        textView.setImportantForAccessibility(2);
        this.f1074a = textView;
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(iC, iC));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setClipToOutline(true);
        imageView.setVisibility(8);
        imageView.setImportantForAccessibility(2);
        this.f1075b = imageView;
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(iC, iC));
        frameLayout.addView(textView);
        frameLayout.addView(imageView);
        frameLayout.setVisibility(8);
        this.f1076c = frameLayout;
    }

    public final void a(Bitmap bitmap) {
        t.e.e(bitmap, "bitmap");
        this.f1077d = true;
        ImageView imageView = this.f1075b;
        imageView.setImageBitmap(bitmap);
        imageView.setVisibility(0);
        this.f1074a.setVisibility(8);
        this.f1076c.setVisibility(0);
    }

    public final void b(String str, String str2) {
        String upperCase;
        t.e.e(str, "name");
        t.e.e(str2, "seed");
        boolean zA = t.e.a(this.f1078e, str2);
        TextView textView = this.f1074a;
        if (!zA) {
            this.f1077d = false;
            ImageView imageView = this.f1075b;
            imageView.setImageDrawable(null);
            imageView.setVisibility(8);
            textView.setVisibility(0);
        }
        this.f1078e = str2;
        String string = y.i.L(str).toString();
        if (string.length() == 0) {
            upperCase = "?";
        } else {
            char[] chars = Character.toChars(string.codePointAt(0));
            t.e.d(chars, "toChars(...)");
            upperCase = new String(chars).toUpperCase(Locale.ROOT);
            t.e.d(upperCase, "toUpperCase(...)");
        }
        textView.setText(upperCase);
        int length = str2.length();
        int iCharAt = 0;
        for (int i2 = 0; i2 < length; i2++) {
            iCharAt = ((iCharAt * 31) + str2.charAt(i2)) & Integer.MAX_VALUE;
        }
        String str3 = f1073f[iCharAt % 4];
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(g0.a(str3, 0.22f));
        FrameLayout frameLayout = this.f1076c;
        Context context = frameLayout.getContext();
        t.e.d(context, "getContext(...)");
        gradientDrawable.setStroke(g0.c(context, 1), Color.parseColor(str3));
        frameLayout.setBackground(gradientDrawable);
        textView.setTextColor(Color.parseColor(str3));
        frameLayout.setVisibility(0);
    }
}
