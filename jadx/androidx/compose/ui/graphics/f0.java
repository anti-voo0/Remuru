package androidx.compose.ui.graphics;

import android.graphics.BlendMode;
import android.graphics.PorterDuff;
import android.os.Build;
import androidx.compose.ui.graphics.n1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: AndroidBlendMode.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0000*\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/graphics/n1;", "", "a", "(I)Z", "Landroid/graphics/PorterDuff$Mode;", "d", "(I)Landroid/graphics/PorterDuff$Mode;", "Landroid/graphics/BlendMode;", "b", "(I)Landroid/graphics/BlendMode;", "c", "(Landroid/graphics/BlendMode;)I", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class f0 {

    /* JADX INFO: compiled from: AndroidBlendMode.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32472a;

        static {
            int[] iArr = new int[e0.a().length];
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.CLEAR)] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(d.a())] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.DST)] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.SRC_OVER)] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.DST_OVER)] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.SRC_IN)] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.DST_IN)] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.SRC_OUT)] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.DST_OUT)] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.SRC_ATOP)] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.DST_ATOP)] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.XOR)] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.PLUS)] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.MODULATE)] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(a0.a())] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(b0.a())] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(c0.a())] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(d0.a())] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(b.a())] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(c.a())] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(e.a())] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(f.a())] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.DIFFERENCE)] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.EXCLUSION)] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.MULTIPLY)] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.HUE)] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.SATURATION)] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.COLOR)] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[androidx.compose.ui.graphics.a.a(BlendMode.LUMINOSITY)] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            f32472a = iArr;
        }
    }

    public static final boolean a(int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        n1.f32781b.getClass();
        return i10 == n1.f32785f || d(i10) != PorterDuff.Mode.SRC_OVER;
    }

    @qd.l
    @androidx.annotation.x0(29)
    public static final BlendMode b(int i10) {
        n1.a aVar = n1.f32781b;
        aVar.getClass();
        if (i10 == n1.f32782c) {
            return BlendMode.CLEAR;
        }
        aVar.getClass();
        if (i10 == n1.f32783d) {
            return d.a();
        }
        aVar.getClass();
        if (i10 == n1.f32784e) {
            return BlendMode.DST;
        }
        aVar.getClass();
        if (i10 == n1.f32785f) {
            return BlendMode.SRC_OVER;
        }
        aVar.getClass();
        if (i10 == n1.f32786g) {
            return BlendMode.DST_OVER;
        }
        aVar.getClass();
        if (i10 == n1.f32787h) {
            return BlendMode.SRC_IN;
        }
        aVar.getClass();
        if (i10 == n1.f32788i) {
            return BlendMode.DST_IN;
        }
        aVar.getClass();
        if (i10 == n1.f32789j) {
            return BlendMode.SRC_OUT;
        }
        aVar.getClass();
        if (i10 == n1.f32790k) {
            return BlendMode.DST_OUT;
        }
        aVar.getClass();
        if (i10 == n1.f32791l) {
            return BlendMode.SRC_ATOP;
        }
        aVar.getClass();
        if (i10 == n1.f32792m) {
            return BlendMode.DST_ATOP;
        }
        aVar.getClass();
        if (i10 == n1.f32793n) {
            return BlendMode.XOR;
        }
        aVar.getClass();
        if (i10 == n1.f32794o) {
            return BlendMode.PLUS;
        }
        aVar.getClass();
        if (i10 == n1.f32795p) {
            return BlendMode.MODULATE;
        }
        aVar.getClass();
        if (i10 == n1.f32796q) {
            return a0.a();
        }
        aVar.getClass();
        if (i10 == n1.f32797r) {
            return b0.a();
        }
        aVar.getClass();
        if (i10 == n1.f32798s) {
            return c0.a();
        }
        aVar.getClass();
        if (i10 == n1.f32799t) {
            return d0.a();
        }
        aVar.getClass();
        if (i10 == n1.f32800u) {
            return b.a();
        }
        aVar.getClass();
        if (i10 == n1.f32801v) {
            return c.a();
        }
        aVar.getClass();
        if (i10 == n1.f32802w) {
            return e.a();
        }
        aVar.getClass();
        if (i10 == n1.f32803x) {
            return f.a();
        }
        aVar.getClass();
        if (i10 == n1.f32804y) {
            return BlendMode.DIFFERENCE;
        }
        aVar.getClass();
        if (i10 == n1.f32805z) {
            return BlendMode.EXCLUSION;
        }
        aVar.getClass();
        if (i10 == n1.A) {
            return BlendMode.MULTIPLY;
        }
        aVar.getClass();
        if (i10 == n1.B) {
            return BlendMode.HUE;
        }
        aVar.getClass();
        if (i10 == n1.C) {
            return BlendMode.SATURATION;
        }
        aVar.getClass();
        if (i10 == n1.D) {
            return BlendMode.COLOR;
        }
        aVar.getClass();
        return i10 == n1.E ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    @androidx.annotation.x0(29)
    public static final int c(@qd.l BlendMode blendMode) {
        switch (a.f32472a[androidx.compose.ui.graphics.a.a(blendMode)]) {
            case 1:
                n1.f32781b.getClass();
                return n1.f32782c;
            case 2:
                n1.f32781b.getClass();
                return n1.f32783d;
            case 3:
                n1.f32781b.getClass();
                return n1.f32784e;
            case 4:
                n1.f32781b.getClass();
                return n1.f32785f;
            case 5:
                n1.f32781b.getClass();
                return n1.f32786g;
            case 6:
                n1.f32781b.getClass();
                return n1.f32787h;
            case 7:
                n1.f32781b.getClass();
                return n1.f32788i;
            case 8:
                n1.f32781b.getClass();
                return n1.f32789j;
            case 9:
                n1.f32781b.getClass();
                return n1.f32790k;
            case 10:
                n1.f32781b.getClass();
                return n1.f32791l;
            case 11:
                n1.f32781b.getClass();
                return n1.f32792m;
            case 12:
                n1.f32781b.getClass();
                return n1.f32793n;
            case 13:
                n1.f32781b.getClass();
                return n1.f32794o;
            case 14:
                n1.f32781b.getClass();
                return n1.f32795p;
            case 15:
                n1.f32781b.getClass();
                return n1.f32796q;
            case 16:
                n1.f32781b.getClass();
                return n1.f32797r;
            case 17:
                n1.f32781b.getClass();
                return n1.f32798s;
            case 18:
                n1.f32781b.getClass();
                return n1.f32799t;
            case 19:
                n1.f32781b.getClass();
                return n1.f32800u;
            case 20:
                n1.f32781b.getClass();
                return n1.f32801v;
            case 21:
                n1.f32781b.getClass();
                return n1.f32802w;
            case 22:
                n1.f32781b.getClass();
                return n1.f32803x;
            case 23:
                n1.f32781b.getClass();
                return n1.f32804y;
            case 24:
                n1.f32781b.getClass();
                return n1.f32805z;
            case 25:
                n1.f32781b.getClass();
                return n1.A;
            case 26:
                n1.f32781b.getClass();
                return n1.B;
            case 27:
                n1.f32781b.getClass();
                return n1.C;
            case 28:
                n1.f32781b.getClass();
                return n1.D;
            case 29:
                n1.f32781b.getClass();
                return n1.E;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @qd.l
    public static final PorterDuff.Mode d(int i10) {
        n1.a aVar = n1.f32781b;
        aVar.getClass();
        if (i10 == n1.f32782c) {
            return PorterDuff.Mode.CLEAR;
        }
        aVar.getClass();
        if (i10 == n1.f32783d) {
            return PorterDuff.Mode.SRC;
        }
        aVar.getClass();
        if (i10 == n1.f32784e) {
            return PorterDuff.Mode.DST;
        }
        aVar.getClass();
        if (i10 == n1.f32785f) {
            return PorterDuff.Mode.SRC_OVER;
        }
        aVar.getClass();
        if (i10 == n1.f32786g) {
            return PorterDuff.Mode.DST_OVER;
        }
        aVar.getClass();
        if (i10 == n1.f32787h) {
            return PorterDuff.Mode.SRC_IN;
        }
        aVar.getClass();
        if (i10 == n1.f32788i) {
            return PorterDuff.Mode.DST_IN;
        }
        aVar.getClass();
        if (i10 == n1.f32789j) {
            return PorterDuff.Mode.SRC_OUT;
        }
        aVar.getClass();
        if (i10 == n1.f32790k) {
            return PorterDuff.Mode.DST_OUT;
        }
        aVar.getClass();
        if (i10 == n1.f32791l) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        aVar.getClass();
        if (i10 == n1.f32792m) {
            return PorterDuff.Mode.DST_ATOP;
        }
        aVar.getClass();
        if (i10 == n1.f32793n) {
            return PorterDuff.Mode.XOR;
        }
        aVar.getClass();
        if (i10 == n1.f32794o) {
            return PorterDuff.Mode.ADD;
        }
        aVar.getClass();
        if (i10 == n1.f32796q) {
            return PorterDuff.Mode.SCREEN;
        }
        aVar.getClass();
        if (i10 == n1.f32797r) {
            return PorterDuff.Mode.OVERLAY;
        }
        aVar.getClass();
        if (i10 == n1.f32798s) {
            return PorterDuff.Mode.DARKEN;
        }
        aVar.getClass();
        if (i10 == n1.f32799t) {
            return PorterDuff.Mode.LIGHTEN;
        }
        aVar.getClass();
        return i10 == n1.f32795p ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }
}