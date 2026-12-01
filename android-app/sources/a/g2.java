package a;

/* JADX INFO: loaded from: classes.dex */
public final class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f148b;

    public g2(String str) {
        this.f147a = str;
    }

    public final boolean a(String str) {
        if (!y.r.f(this.f148b, 0, str.length(), this.f147a, str, false)) {
            return false;
        }
        this.f148b = str.length() + this.f148b;
        return true;
    }

    public final void b() {
        while (true) {
            int i2 = this.f148b;
            String str = this.f147a;
            if (i2 >= str.length()) {
                return;
            }
            if (str.charAt(this.f148b) != ' ' && str.charAt(this.f148b) != '\t' && str.charAt(this.f148b) != '\r' && str.charAt(this.f148b) != '\n') {
                return;
            } else {
                this.f148b++;
            }
        }
    }

    public final String c() {
        if (!d('\"')) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i2 = this.f148b;
            String str = this.f147a;
            if (i2 >= str.length()) {
                return null;
            }
            int i3 = this.f148b;
            this.f148b = i3 + 1;
            char cCharAt = str.charAt(i3);
            if (cCharAt == '\"') {
                return sb.toString();
            }
            if (cCharAt < ' ') {
                return null;
            }
            if (cCharAt != '\\') {
                sb.append(cCharAt);
            } else {
                if (this.f148b >= str.length()) {
                    return null;
                }
                int i4 = this.f148b;
                this.f148b = i4 + 1;
                char cCharAt2 = str.charAt(i4);
                if (cCharAt2 == '\"' || cCharAt2 == '/' || cCharAt2 == '\\') {
                    sb.append(cCharAt2);
                } else if (cCharAt2 == 'b') {
                    sb.append('\b');
                } else if (cCharAt2 == 'f') {
                    sb.append('\f');
                } else if (cCharAt2 == 'n') {
                    sb.append('\n');
                } else if (cCharAt2 == 'r') {
                    sb.append('\r');
                } else if (cCharAt2 == 't') {
                    sb.append('\t');
                } else {
                    if (cCharAt2 != 'u' || this.f148b + 4 > str.length()) {
                        return null;
                    }
                    int i5 = 0;
                    for (int i6 = 0; i6 < 4; i6++) {
                        int i7 = this.f148b;
                        this.f148b = i7 + 1;
                        int iDigit = Character.digit(str.charAt(i7), 16);
                        if (iDigit < 0) {
                            return null;
                        }
                        i5 = (i5 << 4) | iDigit;
                    }
                    sb.append((char) i5);
                }
            }
        }
    }

    public final boolean d(char c2) {
        int i2 = this.f148b;
        String str = this.f147a;
        if (i2 >= str.length() || str.charAt(this.f148b) != c2) {
            return false;
        }
        this.f148b++;
        return true;
    }
}
