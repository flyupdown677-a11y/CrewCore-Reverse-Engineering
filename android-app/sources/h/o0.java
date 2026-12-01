package h;

import dev.crewcore.modloader.v3.R;

/* JADX INFO: loaded from: classes.dex */
public enum o0 {
    IDLE(R.drawable.guide_idle, Integer.valueOf(R.drawable.guide_idle_blink), R.drawable.guide_idle_talk),
    WAVE(R.drawable.guide_wave, Integer.valueOf(R.drawable.guide_wave_blink), R.drawable.guide_wave_talk),
    POINT_LEFT(R.drawable.guide_point_left, Integer.valueOf(R.drawable.guide_point_left_blink), R.drawable.guide_point_left_talk),
    POINT_RIGHT(R.drawable.guide_point_right, Integer.valueOf(R.drawable.guide_point_right_blink), R.drawable.guide_point_right_talk),
    POINT_DOWN(R.drawable.guide_point_down, Integer.valueOf(R.drawable.guide_point_down_blink), R.drawable.guide_point_down_talk),
    POINT_UP(R.drawable.guide_point_up, Integer.valueOf(R.drawable.guide_point_up_blink), R.drawable.guide_point_up_talk),
    THUMBS(R.drawable.guide_thumbs, Integer.valueOf(R.drawable.guide_thumbs_blink), R.drawable.guide_thumbs_talk),
    CHEER(R.drawable.guide_cheer, null, R.drawable.guide_cheer_talk),
    THINK(R.drawable.guide_think, Integer.valueOf(R.drawable.guide_think_blink), R.drawable.guide_think_talk),
    OOPS(R.drawable.guide_oops, Integer.valueOf(R.drawable.guide_oops_blink), R.drawable.guide_oops_talk),
    /* JADX INFO: Fake field, exist only in values array */
    PHONE(R.drawable.guide_phone, Integer.valueOf(R.drawable.guide_phone_blink), R.drawable.guide_phone_talk),
    PRESENT(R.drawable.guide_present, Integer.valueOf(R.drawable.guide_present_blink), R.drawable.guide_present_talk),
    EXCITED(R.drawable.guide_excited, Integer.valueOf(R.drawable.guide_excited_blink), R.drawable.guide_excited_talk),
    EXPLAIN(R.drawable.guide_explain, Integer.valueOf(R.drawable.guide_explain_blink), R.drawable.guide_explain_talk),
    /* JADX INFO: Fake field, exist only in values array */
    BYE(R.drawable.guide_bye, null, R.drawable.guide_bye_talk);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f1223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1224c;

    o0(int i2, Integer num, int i3) {
        this.f1222a = i2;
        this.f1223b = num;
        this.f1224c = i3;
    }
}
