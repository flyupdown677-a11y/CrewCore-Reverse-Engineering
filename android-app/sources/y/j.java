package y;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final d a(Matcher matcher, int i2, CharSequence charSequence) {
        if (matcher.find(i2)) {
            return new d(matcher, charSequence);
        }
        return null;
    }
}
