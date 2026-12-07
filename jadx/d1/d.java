package d1;

import androidx.compose.runtime.internal.y0;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: Device.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\bc\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0006R\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0006R\u0014\u0010!\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0006R\u0014\u0010#\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0006R\u0014\u0010%\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u0006R\u0014\u0010'\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0006R\u0014\u0010)\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u0006R\u0014\u0010+\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u0006R\u0014\u0010-\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u0006R\u0014\u0010/\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010\u0006R\u0014\u00101\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010\u0006R\u0014\u00103\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010\u0006R\u0014\u00105\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u0010\u0006R\u0014\u00107\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u0010\u0006R\u0014\u00109\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u0010\u0006R\u0014\u0010;\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010\u0006R\u0014\u0010=\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010\u0006R\u0014\u0010?\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010\u0006R\u0014\u0010A\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010\u0006R\u0014\u0010C\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010\u0006R\u0014\u0010E\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010\u0006R\u0014\u0010G\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010\u0006R\u0014\u0010I\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010\u0006R\u0014\u0010K\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u0010\u0006R\u0014\u0010M\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bL\u0010\u0006R\u0014\u0010O\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bN\u0010\u0006R\u0014\u0010Q\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bP\u0010\u0006R\u001a\u0010T\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\bR\u0010\u0006\u0012\u0004\bS\u0010\u0003R\u001a\u0010V\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\bU\u0010\u0006\u0012\u0004\b\b\u0010\u0003R\u001a\u0010X\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\bW\u0010\u0006\u0012\u0004\b\n\u0010\u0003R\u001a\u0010Z\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\bY\u0010\u0006\u0012\u0004\b\u0005\u0010\u0003R\u0014\u0010\\\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b[\u0010\u0006R\u0014\u0010^\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b]\u0010\u0006R\u0014\u0010`\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b_\u0010\u0006R\u0014\u0010b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\ba\u0010\u0006R\u0014\u0010d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bc\u0010\u0006R\u0014\u0010f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\be\u0010\u0006¨\u0006g"}, d2 = {"Ld1/d;", "", "<init>", "()V", "", "b", "Ljava/lang/String;", "DEFAULT", "c", "NEXUS_7", "d", "NEXUS_7_2013", "e", "NEXUS_5", "f", "NEXUS_6", "g", "NEXUS_9", "h", "NEXUS_10", "i", "NEXUS_5X", "j", "NEXUS_6P", "k", "PIXEL_C", "l", "PIXEL", "m", "PIXEL_XL", "n", "PIXEL_2", "o", "PIXEL_2_XL", "p", "PIXEL_3", "q", "PIXEL_3_XL", "r", "PIXEL_3A", "s", "PIXEL_3A_XL", "t", "PIXEL_4", "u", "PIXEL_4_XL", "v", "PIXEL_4A", "w", "PIXEL_5", "x", "PIXEL_6", "y", "PIXEL_6_PRO", "z", "PIXEL_6A", "A", "PIXEL_7", "B", "PIXEL_7_PRO", "C", "PIXEL_7A", "D", "PIXEL_8", "E", "PIXEL_8_PRO", "F", "PIXEL_8A", "G", "PIXEL_9", "H", "PIXEL_9_PRO", "I", "PIXEL_9_PRO_FOLD", "J", "PIXEL_9_PRO_XL", "K", "PIXEL_FOLD", "L", "PIXEL_TABLET", "M", "AUTOMOTIVE_1024p", "N", "a", "WEAR_OS_LARGE_ROUND", "O", "WEAR_OS_SMALL_ROUND", "P", "WEAR_OS_SQUARE", "Q", "WEAR_OS_RECT", "R", "PHONE", "S", "FOLDABLE", "T", "TABLET", "U", "DESKTOP", "V", "TV_720p", "W", "TV_1080p", "ui-tooling-preview"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class d {
    public static final int X = 0;

    @qd.l
    public static final String A = "id:pixel_7";

    @qd.l
    public static final String B = "id:pixel_7_pro";

    @qd.l
    public static final String C = "id:pixel_7a";

    @qd.l
    public static final String D = "id:pixel_8";

    @qd.l
    public static final String E = "id:pixel_8_pro";

    @qd.l
    public static final String F = "id:pixel_8a";

    @qd.l
    public static final String G = "id:pixel_9";

    @qd.l
    public static final String H = "id:pixel_9_pro";

    @qd.l
    public static final String I = "id:pixel_9_pro_fold";

    @qd.l
    public static final String J = "id:pixel_9_pro_xl";

    @qd.l
    public static final String K = "id:pixel_fold";

    @qd.l
    public static final String L = "id:pixel_tablet";

    @qd.l
    public static final String M = "id:automotive_1024p_landscape";

    @qd.l
    public static final String N = "id:wearos_large_round";

    @qd.l
    public static final String O = "id:wearos_small_round";

    @qd.l
    public static final String P = "id:wearos_square";

    @qd.l
    public static final String Q = "id:wearos_rect";

    @qd.l
    public static final String R = "spec:width=411dp,height=891dp";

    @qd.l
    public static final String S = "spec:width=673dp,height=841dp";

    @qd.l
    public static final String T = "spec:width=1280dp,height=800dp,dpi=240";

    @qd.l
    public static final String U = "spec:width=1920dp,height=1080dp,dpi=160";

    @qd.l
    public static final String V = "spec:width=1280dp,height=720dp";

    @qd.l
    public static final String W = "spec:width=1920dp,height=1080dp";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final String f96339b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final String f96340c = "id:Nexus 7";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final String f96341d = "id:Nexus 7 2013";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final String f96342e = "id:Nexus 5";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final String f96343f = "id:Nexus 6";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final String f96344g = "id:Nexus 9";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final String f96345h = "name:Nexus 10";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final String f96346i = "id:Nexus 5X";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    public static final String f96347j = "id:Nexus 6P";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    public static final String f96348k = "id:pixel_c";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    public static final String f96349l = "id:pixel";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    public static final String f96350m = "id:pixel_xl";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    public static final String f96351n = "id:pixel_2";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    public static final String f96352o = "id:pixel_2_xl";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    public static final String f96353p = "id:pixel_3";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    public static final String f96354q = "id:pixel_3_xl";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    public static final String f96355r = "id:pixel_3a";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    public static final String f96356s = "id:pixel_3a_xl";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    public static final String f96357t = "id:pixel_4";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    public static final String f96358u = "id:pixel_4_xl";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    public static final String f96359v = "id:pixel_4a";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    public static final String f96360w = "id:pixel_5";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    public static final String f96361x = "id:pixel_6";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    public static final String f96362y = "id:pixel_6_pro";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    public static final String f96363z = "id:pixel_6a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final d f96338a = new d();

    private d() {
    }

    @Deprecated(message = "Use [androidx.wear.tooling.preview.devices.WearDevices.LARGE_ROUND] from the wear:wear-tooling-preview library instead")
    public static /* synthetic */ void a() {
    }

    @Deprecated(message = "Use [androidx.wear.tooling.preview.devices.WearDevices.RECT] from the wear:wear-tooling-preview library instead")
    public static /* synthetic */ void b() {
    }

    @Deprecated(message = "Use [androidx.wear.tooling.preview.devices.WearDevices.SMALL_ROUND] from the wear:wear-tooling-preview library instead")
    public static /* synthetic */ void c() {
    }

    @Deprecated(message = "Use [androidx.wear.tooling.preview.devices.WearDevices.SQUARE] from the wear:wear-tooling-preview library instead")
    public static /* synthetic */ void d() {
    }
}