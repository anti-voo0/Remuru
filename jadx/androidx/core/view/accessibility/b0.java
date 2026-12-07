package androidx.core.view.accessibility;

import android.R;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.c1;
import androidx.annotation.s0;
import androidx.annotation.x0;
import androidx.core.os.b;
import androidx.core.view.accessibility.i0;
import java.lang.ref.WeakReference;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k1.a;

/* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class b0 {
    private static final int A = 67108864;
    public static final int A0 = 8;
    public static final int B = 1;
    public static final int B0 = 16;
    public static final int C = 2;
    public static final int C0 = 32;
    public static final int D = 4;

    @SuppressLint({"MinMaxConstant"})
    public static final int D0 = 50;
    public static final int E = 8;
    private static int E0 = 0;
    public static final int F = 16;
    public static final int G = 32;
    public static final int H = 64;
    public static final int I = 128;
    public static final int J = 256;
    public static final int K = 512;
    public static final int L = 1024;
    public static final int M = 2048;
    public static final int N = 4096;
    public static final int O = 8192;
    public static final int P = 16384;
    public static final int Q = 32768;
    public static final int R = 65536;
    public static final int S = 131072;
    public static final int T = 262144;
    public static final int U = 524288;
    public static final int V = 1048576;
    public static final int W = 2097152;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final int f43751l0 = 1;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final int f43753m0 = 2;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final int f43755n0 = 1;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final int f43757o0 = 2;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final int f43759p0 = 4;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final int f43761q0 = 8;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final int f43763r0 = 16;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f43766t = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f43768u = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f43770v = 4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f43772w = 8;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final int f43773w0 = 20000;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f43774x = 32;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final int f43775x0 = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f43776y = 64;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final int f43777y0 = 2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f43778z = 8388608;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final int f43779z0 = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f43780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public int f43781b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f43782c = -1;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final String f43747j0 = "androidx.core.view.accessibility.action.ARGUMENT_DIRECTION_INT";

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final String f43743h0 = "ACTION_ARGUMENT_MOVE_WINDOW_Y";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final String f43739f0 = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE";

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final String f43735d0 = "android.view.accessibility.action.ARGUMENT_ROW_INT";

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final String f43732b0 = "ACTION_ARGUMENT_SELECTION_END_INT";
    public static final String X = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT";
    public static final String Y = "ACTION_ARGUMENT_HTML_ELEMENT_STRING";
    public static final String Z = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN";

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final String f43769u0 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX";

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final String f43765s0 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f43734d = "AccessibilityNodeInfo.roleDescription";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f43736e = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY";

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final String f43749k0 = "androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f43738f = "androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f43740g = "androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY";

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f43745i0 = "android.view.accessibility.action.ARGUMENT_PRESS_AND_HOLD_DURATION_MILLIS_INT";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f43742h = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final String f43741g0 = "ACTION_ARGUMENT_MOVE_WINDOW_X";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f43744i = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f43746j = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY";

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final String f43737e0 = "android.view.accessibility.action.ARGUMENT_COLUMN_INT";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f43748k = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f43750l = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final String f43733c0 = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f43752m = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f43754n = "androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY";

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final String f43731a0 = "ACTION_ARGUMENT_SELECTION_START_INT";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f43756o = "androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f43758p = "androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f43760q = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f43762r = "androidx.view.accessibility.AccessibilityNodeInfoCompat.MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f43764s = "androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY";

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final String f43771v0 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH";

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final String f43767t0 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_IN_WINDOW_KEY";

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    public static class a {
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        public static final a G;
        public static final a H;
        public static final a I;
        public static final a J;
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;
        public static final a Q;
        public static final a R;
        public static final a S;
        public static final a T;
        public static final a U;
        public static final a V;

        @s0(markerClass = {b.InterfaceC0348b.class})
        public static final a W;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f43805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f43806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<? extends i0.a> f43807c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected final i0 f43808d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f43783e = "A11yActionCompat";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f43784f = new a(1, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f43785g = new a(2, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f43786h = new a(4, null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f43787i = new a(8, null);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f43788j = new a(16, null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f43789k = new a(32, null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f43790l = new a(64, null);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f43791m = new a(128, null);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f43792n = new a(256, (CharSequence) null, (Class<? extends i0.a>) i0.b.class);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final a f43793o = new a(512, (CharSequence) null, (Class<? extends i0.a>) i0.b.class);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f43794p = new a(1024, (CharSequence) null, (Class<? extends i0.a>) i0.c.class);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f43795q = new a(2048, (CharSequence) null, (Class<? extends i0.a>) i0.c.class);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f43796r = new a(4096, null);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final a f43797s = new a(8192, null);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final a f43798t = new a(16384, null);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f43799u = new a(32768, null);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final a f43800v = new a(65536, null);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final a f43801w = new a(131072, (CharSequence) null, (Class<? extends i0.a>) i0.g.class);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final a f43802x = new a(262144, null);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f43803y = new a(524288, null);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f43804z = new a(1048576, null);
        public static final a A = new a(2097152, (CharSequence) null, (Class<? extends i0.a>) i0.h.class);

        static {
            int i10 = Build.VERSION.SDK_INT;
            B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, i0.e.class);
            D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            G = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            H = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            I = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            J = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            K = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            M = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, i0.f.class);
            N = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, i0.d.class);
            O = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            P = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            Q = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            R = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            S = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            T = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            U = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            V = new a(i10 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            W = new a(i10 >= 34 ? d.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i10, CharSequence charSequence) {
            this(null, i10, charSequence, null, null);
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public a a(CharSequence charSequence, i0 i0Var) {
            return new a(null, this.f43806b, charSequence, i0Var, this.f43807c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f43805a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f43805a).getLabel();
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public boolean d(View view, Bundle bundle) {
            if (this.f43808d == null) {
                return false;
            }
            Class<? extends i0.a> cls = this.f43807c;
            i0.a aVar = null;
            if (cls != null) {
                try {
                    i0.a aVarNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                    try {
                        aVarNewInstance.a(bundle);
                    } catch (Exception unused) {
                    }
                    aVar = aVarNewInstance;
                } catch (Exception unused2) {
                }
            }
            return this.f43808d.a(view, aVar);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f43805a;
            return obj2 == null ? aVar.f43805a == null : obj2.equals(aVar.f43805a);
        }

        public int hashCode() {
            Object obj = this.f43805a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("AccessibilityActionCompat: ");
            String strO = b0.o(this.f43806b);
            if (strO.equals("ACTION_UNKNOWN") && c() != null) {
                strO = c().toString();
            }
            sb2.append(strO);
            return sb2.toString();
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public a(int i10, CharSequence charSequence, i0 i0Var) {
            this(null, i10, charSequence, i0Var, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i10, CharSequence charSequence, Class<? extends i0.a> cls) {
            this(null, i10, charSequence, null, cls);
        }

        a(Object obj, int i10, CharSequence charSequence, i0 i0Var, Class<? extends i0.a> cls) {
            this.f43806b = i10;
            this.f43808d = i0Var;
            if (obj == null) {
                this.f43805a = new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence);
            } else {
                this.f43805a = obj;
            }
            this.f43807c = cls;
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    @x0(30)
    private static class b {
        private b() {
        }

        public static Object a(int i10, float f10, float f11, float f12) {
            return new AccessibilityNodeInfo.RangeInfo(i10, f10, f11, f12);
        }

        public static CharSequence b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        public static void c(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    @x0(33)
    private static class c {
        private c() {
        }

        public static g a(boolean z10, int i10, int i11, int i12, int i13, boolean z11, String str, String str2) {
            return new g(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z10).setColumnIndex(i10).setRowIndex(i11).setColumnSpan(i12).setRowSpan(i13).setSelected(z11).setRowTitle(str).setColumnTitle(str2).build());
        }

        public static b0 b(AccessibilityNodeInfo accessibilityNodeInfo, int i10, int i11) {
            return b0.u2(accessibilityNodeInfo.getChild(i10, i11));
        }

        public static String c(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnTitle();
        }

        public static String d(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowTitle();
        }

        public static AccessibilityNodeInfo.ExtraRenderingInfo e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExtraRenderingInfo();
        }

        public static b0 f(AccessibilityNodeInfo accessibilityNodeInfo, int i10) {
            return b0.u2(accessibilityNodeInfo.getParent(i10));
        }

        public static String g(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean h(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }

        public static void i(AccessibilityNodeInfo accessibilityNodeInfo, boolean z10) {
            accessibilityNodeInfo.setTextSelectable(z10);
        }

        public static void j(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
            accessibilityNodeInfo.setUniqueId(str);
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    @x0(34)
    private static class d {
        private d() {
        }

        public static AccessibilityNodeInfo.AccessibilityAction a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static long d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getMinDurationBetweenContentChanges().toMillis();
        }

        public static boolean e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.hasRequestInitialAccessibilityFocus();
        }

        public static boolean f(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }

        public static void g(AccessibilityNodeInfo accessibilityNodeInfo, boolean z10) {
            accessibilityNodeInfo.setAccessibilityDataSensitive(z10);
        }

        public static void h(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.setBoundsInWindow(rect);
        }

        public static void i(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setContainerTitle(charSequence);
        }

        public static void j(AccessibilityNodeInfo accessibilityNodeInfo, long j10) {
            accessibilityNodeInfo.setMinDurationBetweenContentChanges(Duration.ofMillis(j10));
        }

        public static void k(AccessibilityNodeInfo accessibilityNodeInfo, View view, boolean z10) {
            accessibilityNodeInfo.setQueryFromAppProcessEnabled(view, z10);
        }

        public static void l(AccessibilityNodeInfo accessibilityNodeInfo, boolean z10) {
            accessibilityNodeInfo.setRequestInitialAccessibilityFocus(z10);
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    @x0(35)
    private static class e {
        private e() {
        }

        public static f a(int i10, int i11, boolean z10, int i12, int i13, int i14) {
            return new f(new AccessibilityNodeInfo.CollectionInfo.Builder().setRowCount(i10).setColumnCount(i11).setHierarchical(z10).setSelectionMode(i12).setItemCount(i13).setImportantForAccessibilityItemCount(i14).build());
        }

        public static int b(Object obj) {
            return ((AccessibilityNodeInfo.CollectionInfo) obj).getImportantForAccessibilityItemCount();
        }

        public static int c(Object obj) {
            return ((AccessibilityNodeInfo.CollectionInfo) obj).getItemCount();
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    public static class f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f43809b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f43810c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f43811d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f43812e = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f43813a;

        /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
        public static final class a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f43817d;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f43814a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f43815b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f43816c = false;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f43818e = -1;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f43819f = -1;

            public f a() {
                return Build.VERSION.SDK_INT >= 35 ? e.a(this.f43814a, this.f43815b, this.f43816c, this.f43817d, this.f43818e, this.f43819f) : f.h(this.f43814a, this.f43815b, this.f43816c, this.f43817d);
            }

            public a b(int i10) {
                this.f43815b = i10;
                return this;
            }

            public a c(boolean z10) {
                this.f43816c = z10;
                return this;
            }

            public a d(int i10) {
                this.f43819f = i10;
                return this;
            }

            public a e(int i10) {
                this.f43818e = i10;
                return this;
            }

            public a f(int i10) {
                this.f43814a = i10;
                return this;
            }

            public a g(int i10) {
                this.f43817d = i10;
                return this;
            }
        }

        f(Object obj) {
            this.f43813a = obj;
        }

        public static f g(int i10, int i11, boolean z10) {
            return new f(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10));
        }

        public static f h(int i10, int i11, boolean z10, int i12) {
            return new f(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }

        public int a() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.f43813a).getColumnCount();
        }

        public int b() {
            if (Build.VERSION.SDK_INT >= 35) {
                return e.b(this.f43813a);
            }
            return -1;
        }

        public int c() {
            if (Build.VERSION.SDK_INT >= 35) {
                return e.c(this.f43813a);
            }
            return -1;
        }

        public int d() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.f43813a).getRowCount();
        }

        public int e() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.f43813a).getSelectionMode();
        }

        public boolean f() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.f43813a).isHierarchical();
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f43820a;

        /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f43821a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f43822b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f43823c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f43824d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f43825e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f43826f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private String f43827g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private String f43828h;

            public g a() {
                return Build.VERSION.SDK_INT >= 33 ? c.a(this.f43821a, this.f43822b, this.f43823c, this.f43824d, this.f43825e, this.f43826f, this.f43827g, this.f43828h) : new g(AccessibilityNodeInfo.CollectionItemInfo.obtain(this.f43823c, this.f43825e, this.f43822b, this.f43824d, this.f43821a, this.f43826f));
            }

            public a b(int i10) {
                this.f43822b = i10;
                return this;
            }

            public a c(int i10) {
                this.f43824d = i10;
                return this;
            }

            public a d(String str) {
                this.f43828h = str;
                return this;
            }

            public a e(boolean z10) {
                this.f43821a = z10;
                return this;
            }

            public a f(int i10) {
                this.f43823c = i10;
                return this;
            }

            public a g(int i10) {
                this.f43825e = i10;
                return this;
            }

            public a h(String str) {
                this.f43827g = str;
                return this;
            }

            public a i(boolean z10) {
                this.f43826f = z10;
                return this;
            }
        }

        g(Object obj) {
            this.f43820a = obj;
        }

        public static g i(int i10, int i11, int i12, int i13, boolean z10) {
            return new g(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10));
        }

        public static g j(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new g(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }

        public int a() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f43820a).getColumnIndex();
        }

        public int b() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f43820a).getColumnSpan();
        }

        public String c() {
            if (Build.VERSION.SDK_INT >= 33) {
                return c.c(this.f43820a);
            }
            return null;
        }

        public int d() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f43820a).getRowIndex();
        }

        public int e() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f43820a).getRowSpan();
        }

        public String f() {
            if (Build.VERSION.SDK_INT >= 33) {
                return c.d(this.f43820a);
            }
            return null;
        }

        @Deprecated
        public boolean g() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f43820a).isHeading();
        }

        public boolean h() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f43820a).isSelected();
        }
    }

    @Deprecated
    public b0(Object obj) {
        this.f43780a = (AccessibilityNodeInfo) obj;
    }

    public static b0 O0() {
        return new b0(AccessibilityNodeInfo.obtain());
    }

    public static b0 P0(View view) {
        return new b0(AccessibilityNodeInfo.obtain(view));
    }

    public static b0 Q0(View view, int i10) {
        return u2(AccessibilityNodeInfo.obtain(view, i10));
    }

    private SparseArray<WeakReference<ClickableSpan>> R(View view) {
        SparseArray<WeakReference<ClickableSpan>> sparseArrayY = Y(view);
        if (sparseArrayY != null) {
            return sparseArrayY;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(a.e.f104268g0, sparseArray);
        return sparseArray;
    }

    public static b0 R0(b0 b0Var) {
        return new b0(AccessibilityNodeInfo.obtain(b0Var.f43780a));
    }

    private SparseArray<WeakReference<ClickableSpan>> Y(View view) {
        return (SparseArray) view.getTag(a.e.f104268g0);
    }

    private void Z0(View view) {
        SparseArray<WeakReference<ClickableSpan>> sparseArrayY = Y(view);
        if (sparseArrayY != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < sparseArrayY.size(); i10++) {
                if (sparseArrayY.valueAt(i10).get() == null) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                sparseArrayY.remove(((Integer) arrayList.get(i11)).intValue());
            }
        }
    }

    private void d1(int i10, boolean z10) {
        Bundle bundleH = H();
        if (bundleH != null) {
            int i11 = bundleH.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i10);
            if (!z10) {
                i10 = 0;
            }
            bundleH.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i10 | i11);
        }
    }

    private void e(ClickableSpan clickableSpan, Spanned spanned, int i10) {
        i("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        i("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        i("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        i("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i10));
    }

    private void h() {
        this.f43780a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f43780a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f43780a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f43780a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    private List<Integer> i(String str) {
        ArrayList<Integer> integerArrayList = this.f43780a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f43780a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    private boolean m0() {
        return !i("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    private int n0(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                if (clickableSpan.equals(sparseArray.valueAt(i10).get())) {
                    return sparseArray.keyAt(i10);
                }
            }
        }
        int i11 = E0;
        E0 = i11 + 1;
        return i11;
    }

    static String o(int i10) {
        if (i10 == 1) {
            return "ACTION_FOCUS";
        }
        if (i10 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i10) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i10) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i10) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i10) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private boolean r(int i10) {
        Bundle bundleH = H();
        return bundleH != null && (bundleH.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) == i10;
    }

    public static b0 t2(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new b0(accessibilityNodeInfo);
    }

    static b0 u2(Object obj) {
        if (obj != null) {
            return new b0(obj);
        }
        return null;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static ClickableSpan[] z(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    public f A() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo = this.f43780a.getCollectionInfo();
        if (collectionInfo != null) {
            return new f(collectionInfo);
        }
        return null;
    }

    public boolean A0() {
        return this.f43780a.isFocused();
    }

    public void A1(boolean z10) {
        d1(67108864, z10);
    }

    public g B() {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = this.f43780a.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            return new g(collectionItemInfo);
        }
        return null;
    }

    public boolean B0() {
        return r(67108864);
    }

    public void B1(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f43780a.setHeading(z10);
        } else {
            d1(2, z10);
        }
    }

    public CharSequence C() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f43780a) : this.f43780a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public boolean C0() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f43780a.isHeading();
        }
        if (r(2)) {
            return true;
        }
        g gVarB = B();
        return gVarB != null && gVarB.g();
    }

    public void C1(CharSequence charSequence) {
        this.f43780a.setHintText(charSequence);
    }

    public CharSequence D() {
        return this.f43780a.getContentDescription();
    }

    public boolean D0() {
        return this.f43780a.isImportantForAccessibility();
    }

    public void D1(boolean z10) {
        this.f43780a.setImportantForAccessibility(z10);
    }

    public int E() {
        return this.f43780a.getDrawingOrder();
    }

    public boolean E0() {
        return this.f43780a.isLongClickable();
    }

    public void E1(int i10) {
        this.f43780a.setInputType(i10);
    }

    public CharSequence F() {
        return this.f43780a.getError();
    }

    public boolean F0() {
        return this.f43780a.isMultiLine();
    }

    public void F1(View view) {
        this.f43780a.setLabelFor(view);
    }

    public AccessibilityNodeInfo.ExtraRenderingInfo G() {
        if (Build.VERSION.SDK_INT >= 33) {
            return c.e(this.f43780a);
        }
        return null;
    }

    public boolean G0() {
        return this.f43780a.isPassword();
    }

    public void G1(View view, int i10) {
        this.f43780a.setLabelFor(view, i10);
    }

    public Bundle H() {
        return this.f43780a.getExtras();
    }

    public boolean H0() {
        return Build.VERSION.SDK_INT >= 28 ? this.f43780a.isScreenReaderFocusable() : r(1);
    }

    public void H1(View view) {
        this.f43780a.setLabeledBy(view);
    }

    public CharSequence I() {
        return this.f43780a.getHintText();
    }

    public boolean I0() {
        return this.f43780a.isScrollable();
    }

    public void I1(View view, int i10) {
        this.f43780a.setLabeledBy(view, i10);
    }

    @Deprecated
    public Object J() {
        return this.f43780a;
    }

    public boolean J0() {
        return this.f43780a.isSelected();
    }

    public void J1(int i10) {
        this.f43780a.setLiveRegion(i10);
    }

    public int K() {
        return this.f43780a.getInputType();
    }

    public boolean K0() {
        return this.f43780a.isShowingHintText();
    }

    public void K1(boolean z10) {
        this.f43780a.setLongClickable(z10);
    }

    public b0 L() {
        return u2(this.f43780a.getLabelFor());
    }

    public boolean L0() {
        return Build.VERSION.SDK_INT >= 29 ? this.f43780a.isTextEntryKey() : r(8);
    }

    public void L1(int i10) {
        this.f43780a.setMaxTextLength(i10);
    }

    public b0 M() {
        return u2(this.f43780a.getLabeledBy());
    }

    public boolean M0() {
        return Build.VERSION.SDK_INT >= 33 ? c.h(this.f43780a) : r(8388608);
    }

    public void M1(long j10) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.j(this.f43780a, j10);
        } else {
            this.f43780a.getExtras().putLong("androidx.view.accessibility.AccessibilityNodeInfoCompat.MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY", j10);
        }
    }

    public int N() {
        return this.f43780a.getLiveRegion();
    }

    public boolean N0() {
        return this.f43780a.isVisibleToUser();
    }

    public void N1(int i10) {
        this.f43780a.setMovementGranularities(i10);
    }

    public int O() {
        return this.f43780a.getMaxTextLength();
    }

    public void O1(boolean z10) {
        this.f43780a.setMultiLine(z10);
    }

    public long P() {
        return Build.VERSION.SDK_INT >= 34 ? d.d(this.f43780a) : this.f43780a.getExtras().getLong("androidx.view.accessibility.AccessibilityNodeInfoCompat.MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY");
    }

    public void P1(CharSequence charSequence) {
        this.f43780a.setPackageName(charSequence);
    }

    public int Q() {
        return this.f43780a.getMovementGranularities();
    }

    public void Q1(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f43780a.setPaneTitle(charSequence);
        } else {
            this.f43780a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public void R1(View view) {
        this.f43781b = -1;
        this.f43780a.setParent(view);
    }

    public CharSequence S() {
        return this.f43780a.getPackageName();
    }

    public boolean S0(int i10) {
        return this.f43780a.performAction(i10);
    }

    public void S1(View view, int i10) {
        this.f43781b = i10;
        this.f43780a.setParent(view, i10);
    }

    public CharSequence T() {
        return Build.VERSION.SDK_INT >= 28 ? this.f43780a.getPaneTitle() : this.f43780a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY");
    }

    public boolean T0(int i10, Bundle bundle) {
        return this.f43780a.performAction(i10, bundle);
    }

    public void T1(boolean z10) {
        this.f43780a.setPassword(z10);
    }

    public b0 U() {
        return u2(this.f43780a.getParent());
    }

    @Deprecated
    public void U0() {
    }

    public void U1(View view, boolean z10) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.k(this.f43780a, view, z10);
        }
    }

    public b0 V(int i10) {
        return Build.VERSION.SDK_INT >= 33 ? c.f(this.f43780a, i10) : U();
    }

    public boolean V0() {
        return this.f43780a.refresh();
    }

    public void V1(h hVar) {
        this.f43780a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) hVar.f43832a);
    }

    public h W() {
        AccessibilityNodeInfo.RangeInfo rangeInfo = this.f43780a.getRangeInfo();
        if (rangeInfo != null) {
            return new h(rangeInfo);
        }
        return null;
    }

    public boolean W0(a aVar) {
        return this.f43780a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f43805a);
    }

    @SuppressLint({"GetterSetterNames"})
    public void W1(boolean z10) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.l(this.f43780a, z10);
        } else {
            d1(32, z10);
        }
    }

    public CharSequence X() {
        return this.f43780a.getExtras().getCharSequence("AccessibilityNodeInfo.roleDescription");
    }

    public boolean X0(View view) {
        return this.f43780a.removeChild(view);
    }

    public void X1(CharSequence charSequence) {
        this.f43780a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public boolean Y0(View view, int i10) {
        return this.f43780a.removeChild(view, i10);
    }

    public void Y1(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f43780a.setScreenReaderFocusable(z10);
        } else {
            d1(1, z10);
        }
    }

    public CharSequence Z() {
        return Build.VERSION.SDK_INT >= 30 ? b.b(this.f43780a) : this.f43780a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void Z1(boolean z10) {
        this.f43780a.setScrollable(z10);
    }

    public void a(int i10) {
        this.f43780a.addAction(i10);
    }

    public CharSequence a0() {
        if (!m0()) {
            return this.f43780a.getText();
        }
        List<Integer> listI = i("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> listI2 = i("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> listI3 = i("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> listI4 = i("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f43780a.getText(), 0, this.f43780a.getText().length()));
        for (int i10 = 0; i10 < listI.size(); i10++) {
            spannableString.setSpan(new androidx.core.view.accessibility.a(listI4.get(i10).intValue(), this, H().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), listI.get(i10).intValue(), listI2.get(i10).intValue(), listI3.get(i10).intValue());
        }
        return spannableString;
    }

    public void a1(boolean z10) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.g(this.f43780a, z10);
        } else {
            d1(64, z10);
        }
    }

    public void a2(boolean z10) {
        this.f43780a.setSelected(z10);
    }

    public void b(a aVar) {
        this.f43780a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f43805a);
    }

    public int b0() {
        return this.f43780a.getTextSelectionEnd();
    }

    public void b1(boolean z10) {
        this.f43780a.setAccessibilityFocused(z10);
    }

    public void b2(boolean z10) {
        this.f43780a.setShowingHintText(z10);
    }

    public void c(View view) {
        this.f43780a.addChild(view);
    }

    public int c0() {
        return this.f43780a.getTextSelectionStart();
    }

    public void c1(List<String> list) {
        this.f43780a.setAvailableExtraData(list);
    }

    public void c2(View view) {
        this.f43782c = -1;
        this.f43780a.setSource(view);
    }

    public void d(View view, int i10) {
        this.f43780a.addChild(view, i10);
    }

    public CharSequence d0() {
        return Build.VERSION.SDK_INT >= 28 ? this.f43780a.getTooltipText() : this.f43780a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    public void d2(View view, int i10) {
        this.f43782c = i10;
        this.f43780a.setSource(view, i10);
    }

    public i e0() {
        AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo;
        if (Build.VERSION.SDK_INT < 29 || (touchDelegateInfo = this.f43780a.getTouchDelegateInfo()) == null) {
            return null;
        }
        return new i(touchDelegateInfo);
    }

    @Deprecated
    public void e1(Rect rect) {
        this.f43780a.setBoundsInParent(rect);
    }

    public void e2(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.c(this.f43780a, charSequence);
        } else {
            this.f43780a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f43780a;
        if (accessibilityNodeInfo == null) {
            if (b0Var.f43780a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(b0Var.f43780a)) {
            return false;
        }
        return this.f43782c == b0Var.f43782c && this.f43781b == b0Var.f43781b;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void f(CharSequence charSequence, View view) {
    }

    public b0 f0() {
        return u2(this.f43780a.getTraversalAfter());
    }

    public void f1(Rect rect) {
        this.f43780a.setBoundsInScreen(rect);
    }

    public void f2(CharSequence charSequence) {
        this.f43780a.setText(charSequence);
    }

    public boolean g() {
        return this.f43780a.canOpenPopup();
    }

    public b0 g0() {
        return u2(this.f43780a.getTraversalBefore());
    }

    public void g1(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.h(this.f43780a, rect);
        } else {
            this.f43780a.getExtras().putParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY", rect);
        }
    }

    public void g2(boolean z10) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f43780a.setTextEntryKey(z10);
        } else {
            d1(8, z10);
        }
    }

    public String h0() {
        return Build.VERSION.SDK_INT >= 33 ? c.g(this.f43780a) : this.f43780a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void h1(boolean z10) {
        this.f43780a.setCanOpenPopup(z10);
    }

    public void h2(boolean z10) {
        if (Build.VERSION.SDK_INT >= 33) {
            c.i(this.f43780a, z10);
        } else {
            d1(8388608, z10);
        }
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f43780a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public String i0() {
        return this.f43780a.getViewIdResourceName();
    }

    public void i1(boolean z10) {
        this.f43780a.setCheckable(z10);
    }

    public void i2(int i10, int i11) {
        this.f43780a.setTextSelection(i10, i11);
    }

    public List<b0> j(String str) {
        ArrayList arrayList = new ArrayList();
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText = this.f43780a.findAccessibilityNodeInfosByText(str);
        int size = listFindAccessibilityNodeInfosByText.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new b0(listFindAccessibilityNodeInfosByText.get(i10)));
        }
        return arrayList;
    }

    public j0 j0() {
        return j0.y(this.f43780a.getWindow());
    }

    public void j1(boolean z10) {
        this.f43780a.setChecked(z10);
    }

    public void j2(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f43780a.setTooltipText(charSequence);
        } else {
            this.f43780a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY", charSequence);
        }
    }

    public List<b0> k(String str) {
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = this.f43780a.findAccessibilityNodeInfosByViewId(str);
        ArrayList arrayList = new ArrayList();
        Iterator<AccessibilityNodeInfo> it = listFindAccessibilityNodeInfosByViewId.iterator();
        while (it.hasNext()) {
            arrayList.add(new b0(it.next()));
        }
        return arrayList;
    }

    public int k0() {
        return this.f43780a.getWindowId();
    }

    public void k1(CharSequence charSequence) {
        this.f43780a.setClassName(charSequence);
    }

    public void k2(i iVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f43780a.setTouchDelegateInfo(iVar.f43833a);
        }
    }

    public b0 l(int i10) {
        return u2(this.f43780a.findFocus(i10));
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public boolean l0() {
        return Build.VERSION.SDK_INT >= 34 ? d.e(this.f43780a) : r(32);
    }

    public void l1(boolean z10) {
        this.f43780a.setClickable(z10);
    }

    public void l2(View view) {
        this.f43780a.setTraversalAfter(view);
    }

    public b0 m(int i10) {
        return u2(this.f43780a.focusSearch(i10));
    }

    public void m1(Object obj) {
        this.f43780a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((f) obj).f43813a);
    }

    public void m2(View view, int i10) {
        this.f43780a.setTraversalAfter(view, i10);
    }

    public List<a> n() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f43780a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new a(actionList.get(i10)));
        }
        return arrayList;
    }

    public void n1(Object obj) {
        this.f43780a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((g) obj).f43820a);
    }

    public void n2(View view) {
        this.f43780a.setTraversalBefore(view);
    }

    public boolean o0() {
        return Build.VERSION.SDK_INT >= 34 ? d.f(this.f43780a) : r(64);
    }

    public void o1(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.i(this.f43780a, charSequence);
        } else {
            this.f43780a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY", charSequence);
        }
    }

    public void o2(View view, int i10) {
        this.f43780a.setTraversalBefore(view, i10);
    }

    @Deprecated
    public int p() {
        return this.f43780a.getActions();
    }

    public boolean p0() {
        return this.f43780a.isAccessibilityFocused();
    }

    public void p1(CharSequence charSequence) {
        this.f43780a.setContentDescription(charSequence);
    }

    public void p2(String str) {
        if (Build.VERSION.SDK_INT >= 33) {
            c.j(this.f43780a, str);
        } else {
            this.f43780a.getExtras().putString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY", str);
        }
    }

    public List<String> q() {
        return this.f43780a.getAvailableExtraData();
    }

    public boolean q0() {
        return this.f43780a.isCheckable();
    }

    public void q1(boolean z10) {
        this.f43780a.setContentInvalid(z10);
    }

    public void q2(String str) {
        this.f43780a.setViewIdResourceName(str);
    }

    public boolean r0() {
        return this.f43780a.isChecked();
    }

    public void r1(boolean z10) {
        this.f43780a.setContextClickable(z10);
    }

    public void r2(boolean z10) {
        this.f43780a.setVisibleToUser(z10);
    }

    @Deprecated
    public void s(Rect rect) {
        this.f43780a.getBoundsInParent(rect);
    }

    public boolean s0() {
        return this.f43780a.isClickable();
    }

    public void s1(boolean z10) {
        this.f43780a.setDismissable(z10);
    }

    public AccessibilityNodeInfo s2() {
        return this.f43780a;
    }

    public void t(Rect rect) {
        this.f43780a.getBoundsInScreen(rect);
    }

    public boolean t0() {
        return this.f43780a.isContentInvalid();
    }

    public void t1(int i10) {
        this.f43780a.setDrawingOrder(i10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        s(rect);
        sb2.append("; boundsInParent: " + rect);
        t(rect);
        sb2.append("; boundsInScreen: " + rect);
        u(rect);
        sb2.append("; boundsInWindow: " + rect);
        sb2.append("; packageName: ");
        sb2.append(S());
        sb2.append("; className: ");
        sb2.append(y());
        sb2.append("; text: ");
        sb2.append(a0());
        sb2.append("; error: ");
        sb2.append(F());
        sb2.append("; maxTextLength: ");
        sb2.append(O());
        sb2.append("; stateDescription: ");
        sb2.append(Z());
        sb2.append("; contentDescription: ");
        sb2.append(D());
        sb2.append("; tooltipText: ");
        sb2.append(d0());
        sb2.append("; viewIdResName: ");
        sb2.append(i0());
        sb2.append("; uniqueId: ");
        sb2.append(h0());
        sb2.append("; checkable: ");
        sb2.append(q0());
        sb2.append("; checked: ");
        sb2.append(r0());
        sb2.append("; fieldRequired: ");
        sb2.append(y0());
        sb2.append("; focusable: ");
        sb2.append(z0());
        sb2.append("; focused: ");
        sb2.append(A0());
        sb2.append("; selected: ");
        sb2.append(J0());
        sb2.append("; clickable: ");
        sb2.append(s0());
        sb2.append("; longClickable: ");
        sb2.append(E0());
        sb2.append("; contextClickable: ");
        sb2.append(u0());
        sb2.append("; enabled: ");
        sb2.append(x0());
        sb2.append("; password: ");
        sb2.append(G0());
        sb2.append("; scrollable: " + I0());
        sb2.append("; containerTitle: ");
        sb2.append(C());
        sb2.append("; granularScrollingSupported: ");
        sb2.append(B0());
        sb2.append("; importantForAccessibility: ");
        sb2.append(D0());
        sb2.append("; visible: ");
        sb2.append(N0());
        sb2.append("; isTextSelectable: ");
        sb2.append(M0());
        sb2.append("; accessibilityDataSensitive: ");
        sb2.append(o0());
        sb2.append("; [");
        List<a> listN = n();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) listN;
            if (i10 >= arrayList.size()) {
                sb2.append("]");
                return sb2.toString();
            }
            a aVar = (a) arrayList.get(i10);
            String strO = o(aVar.b());
            if (strO.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                strO = aVar.c().toString();
            }
            sb2.append(strO);
            if (i10 != arrayList.size() - 1) {
                sb2.append(", ");
            }
            i10++;
        }
    }

    public void u(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f43780a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f43780a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public boolean u0() {
        return this.f43780a.isContextClickable();
    }

    public void u1(boolean z10) {
        this.f43780a.setEditable(z10);
    }

    public b0 v(int i10) {
        return u2(this.f43780a.getChild(i10));
    }

    public boolean v0() {
        return this.f43780a.isDismissable();
    }

    public void v1(boolean z10) {
        this.f43780a.setEnabled(z10);
    }

    public b0 w(int i10, int i11) {
        return Build.VERSION.SDK_INT >= 33 ? c.b(this.f43780a, i10, i11) : v(i10);
    }

    public boolean w0() {
        return this.f43780a.isEditable();
    }

    public void w1(CharSequence charSequence) {
        this.f43780a.setError(charSequence);
    }

    public int x() {
        return this.f43780a.getChildCount();
    }

    public boolean x0() {
        return this.f43780a.isEnabled();
    }

    public void x1(boolean z10) {
        this.f43780a.getExtras().putBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY", z10);
    }

    public CharSequence y() {
        return this.f43780a.getClassName();
    }

    public boolean y0() {
        return this.f43780a.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY");
    }

    public void y1(boolean z10) {
        this.f43780a.setFocusable(z10);
    }

    public boolean z0() {
        return this.f43780a.isFocusable();
    }

    public void z1(boolean z10) {
        this.f43780a.setFocused(z10);
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    public static class h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f43829b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f43830c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f43831d = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f43832a;

        h(Object obj) {
            this.f43832a = obj;
        }

        public static h e(int i10, float f10, float f11, float f12) {
            return new h(AccessibilityNodeInfo.RangeInfo.obtain(i10, f10, f11, f12));
        }

        public float a() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f43832a).getCurrent();
        }

        public float b() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f43832a).getMax();
        }

        public float c() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f43832a).getMin();
        }

        public int d() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f43832a).getType();
        }

        public h(int i10, float f10, float f11, float f12) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.f43832a = b.a(i10, f10, f11, f12);
            } else {
                this.f43832a = AccessibilityNodeInfo.RangeInfo.obtain(i10, f10, f11, f12);
            }
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AccessibilityNodeInfo.TouchDelegateInfo f43833a;

        public i(Map<Region, View> map) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f43833a = f0.a(map);
            } else {
                this.f43833a = null;
            }
        }

        public Region a(@androidx.annotation.g0(from = 0) int i10) {
            if (Build.VERSION.SDK_INT >= 29) {
                return this.f43833a.getRegionAt(i10);
            }
            return null;
        }

        @androidx.annotation.g0(from = 0)
        public int b() {
            if (Build.VERSION.SDK_INT >= 29) {
                return this.f43833a.getRegionCount();
            }
            return 0;
        }

        public b0 c(Region region) {
            AccessibilityNodeInfo targetForRegion;
            if (Build.VERSION.SDK_INT < 29 || (targetForRegion = this.f43833a.getTargetForRegion(region)) == null) {
                return null;
            }
            return b0.t2(targetForRegion);
        }

        i(AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo) {
            this.f43833a = touchDelegateInfo;
        }
    }

    private b0(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f43780a = accessibilityNodeInfo;
    }
}