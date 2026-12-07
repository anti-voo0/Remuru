package w7;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.lzf.easyfloat.core.e;
import com.lzf.easyfloat.data.FloatConfig;
import com.lzf.easyfloat.interfaces.a;
import com.lzf.easyfloat.interfaces.f;
import com.lzf.easyfloat.interfaces.g;
import com.lzf.easyfloat.utils.h;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: EasyFloat.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lw7/b;", "", "<init>", "()V", "a", "b", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final C1334b f119432a = new C1334b();

    /* JADX INFO: compiled from: EasyFloat.kt */
    @Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010#\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u00162\b\b\u0002\u0010!\u001a\u00020\u00162\b\b\u0002\u0010\"\u001a\u00020\u0016H\u0007¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0016¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)J7\u0010.\u001a\u00020\u00002\b\b\u0002\u0010*\u001a\u00020\u00162\b\b\u0002\u0010+\u001a\u00020\u00162\b\b\u0002\u0010,\u001a\u00020\u00162\b\b\u0002\u0010-\u001a\u00020\u0016H\u0007¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00002\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\u00002\u0006\u00107\u001a\u000203¢\u0006\u0004\b8\u00106J\u0015\u0010:\u001a\u00020\u00002\u0006\u00109\u001a\u000203¢\u0006\u0004\b:\u00106J\u0015\u0010=\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J*\u0010D\u001a\u00020\u00002\u001b\u0010C\u001a\u0017\u0012\b\u0012\u00060@R\u00020A\u0012\u0004\u0012\u00020\u00060?¢\u0006\u0002\bB¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\u00002\b\u0010G\u001a\u0004\u0018\u00010F¢\u0006\u0004\bH\u0010IJ\u0015\u0010L\u001a\u00020\u00002\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bL\u0010MJ!\u0010P\u001a\u00020\u00002\b\b\u0002\u0010N\u001a\u0002032\b\b\u0002\u0010O\u001a\u000203¢\u0006\u0004\bP\u0010QJ)\u0010U\u001a\u00020\u00002\u001a\u0010T\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030S0R\"\u0006\u0012\u0002\b\u00030S¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\u0006¢\u0006\u0004\bW\u0010\bJ\u0017\u0010Y\u001a\u00020\u00062\u0006\u0010X\u001a\u000203H\u0016¢\u0006\u0004\bY\u0010ZR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010[R\u0014\u0010^\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010]¨\u0006_"}, d2 = {"Lw7/b$a;", "Lcom/lzf/easyfloat/interfaces/g;", "Landroid/content/Context;", "activity", "<init>", "(Landroid/content/Context;)V", "", "c", "()V", "g", "", "reason", "b", "(Ljava/lang/String;)V", "Ly7/b;", "sidePattern", "H", "(Ly7/b;)Lw7/b$a;", "Ly7/a;", "showPattern", "G", "(Ly7/a;)Lw7/b$a;", "", "layoutId", "Lcom/lzf/easyfloat/interfaces/f;", "invokeView", "x", "(ILcom/lzf/easyfloat/interfaces/f;)Lw7/b$a;", "Landroid/view/View;", "layoutView", "z", "(Landroid/view/View;Lcom/lzf/easyfloat/interfaces/f;)Lw7/b$a;", "gravity", "offsetX", "offsetY", "t", "(III)Lw7/b$a;", "C", "(I)Lw7/b$a;", "y", "D", "(II)Lw7/b$a;", "left", "top", "right", "bottom", "m", "(IIII)Lw7/b$a;", "floatTag", "I", "(Ljava/lang/String;)Lw7/b$a;", "", "dragEnable", "p", "(Z)Lw7/b$a;", "immersionStatusBar", "v", "hasEditText", "d", "Lcom/lzf/easyfloat/interfaces/d;", "callbacks", "f", "(Lcom/lzf/easyfloat/interfaces/d;)Lw7/b$a;", "Lkotlin/Function1;", "Lcom/lzf/easyfloat/interfaces/a$a;", "Lcom/lzf/easyfloat/interfaces/a;", "Lkotlin/ExtensionFunctionType;", "builder", "e", "(Lkotlin/jvm/functions/Function1;)Lw7/b$a;", "Lcom/lzf/easyfloat/interfaces/c;", "floatAnimator", "h", "(Lcom/lzf/easyfloat/interfaces/c;)Lw7/b$a;", "Lcom/lzf/easyfloat/interfaces/b;", "displayHeight", "o", "(Lcom/lzf/easyfloat/interfaces/b;)Lw7/b$a;", "widthMatch", "heightMatch", "E", "(ZZ)Lw7/b$a;", "", "Ljava/lang/Class;", "clazz", "q", "([Ljava/lang/Class;)Lw7/b$a;", "J", "isOpen", "a", "(Z)V", "Landroid/content/Context;", "Lcom/lzf/easyfloat/data/FloatConfig;", "Lcom/lzf/easyfloat/data/FloatConfig;", "config", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final Context f119433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final FloatConfig f119434b;

        public a(@l Context activity) {
            Intrinsics.p(activity, "activity");
            this.f119433a = activity;
            this.f119434b = new FloatConfig(null, null, null, false, false, false, false, false, false, null, null, false, false, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, false, 0, 536870911, null);
        }

        public static /* synthetic */ a A(a aVar, int i10, f fVar, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                fVar = null;
            }
            aVar.x(i10, fVar);
            return aVar;
        }

        public static /* synthetic */ a B(a aVar, View view, f fVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                fVar = null;
            }
            aVar.z(view, fVar);
            return aVar;
        }

        public static /* synthetic */ a F(a aVar, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            if ((i10 & 2) != 0) {
                z11 = false;
            }
            aVar.E(z10, z11);
            return aVar;
        }

        private final void b(String str) throws Exception {
            Function3 function3E;
            com.lzf.easyfloat.interfaces.d callbacks = this.f119434b.getCallbacks();
            if (callbacks != null) {
                callbacks.c(false, str, null);
            }
            com.lzf.easyfloat.interfaces.a floatCallbacks = this.f119434b.getFloatCallbacks();
            if (floatCallbacks != null && (function3E = floatCallbacks.a().e()) != null) {
                function3E.r(Boolean.FALSE, str, null);
            }
            h.f92979a.i(str);
            int iHashCode = str.hashCode();
            if (iHashCode != 324317221) {
                if (iHashCode != 832581388) {
                    if (iHashCode != 952571600 || !str.equals("Uninitialized exception. You need to initialize in the application.")) {
                        return;
                    }
                } else if (!str.equals("No layout exception. You need to set up the layout file.")) {
                    return;
                }
            } else if (!str.equals("Context exception. Activity float need to pass in a activity context.")) {
                return;
            }
            throw new Exception(str);
        }

        private final void c() {
            e.f92913a.b(this.f119433a, this.f119434b);
        }

        private final void g() throws Exception {
            Context context = this.f119433a;
            if (context instanceof Activity) {
                z7.c.j((Activity) context, this);
            } else {
                b("Context exception. Request Permission need to pass in a activity context.");
            }
        }

        public static /* synthetic */ a n(a aVar, int i10, int i11, int i12, int i13, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                i10 = 0;
            }
            if ((i14 & 2) != 0) {
                i11 = -com.lzf.easyfloat.utils.b.f92955a.g(aVar.f119433a);
            }
            if ((i14 & 4) != 0) {
                i12 = com.lzf.easyfloat.utils.b.f92955a.f(aVar.f119433a);
            }
            if ((i14 & 8) != 0) {
                i13 = com.lzf.easyfloat.utils.b.f92955a.d(aVar.f119433a);
            }
            aVar.m(i10, i11, i12, i13);
            return aVar;
        }

        public static /* synthetic */ a u(a aVar, int i10, int i11, int i12, int i13, Object obj) {
            if ((i13 & 2) != 0) {
                i11 = 0;
            }
            if ((i13 & 4) != 0) {
                i12 = 0;
            }
            aVar.t(i10, i11, i12);
            return aVar;
        }

        @l
        public final a C(int i10) {
            this.f119434b.setLayoutChangedGravity(i10);
            return this;
        }

        @l
        public final a D(int i10, int i11) {
            this.f119434b.setLocationPair(new Pair(Integer.valueOf(i10), Integer.valueOf(i11)));
            return this;
        }

        @l
        public final a E(boolean z10, boolean z11) {
            this.f119434b.setWidthMatch(z10);
            this.f119434b.setHeightMatch(z11);
            return this;
        }

        @l
        public final a G(@l y7.a showPattern) {
            Intrinsics.p(showPattern, "showPattern");
            this.f119434b.setShowPattern(showPattern);
            return this;
        }

        @l
        public final a H(@l y7.b sidePattern) {
            Intrinsics.p(sidePattern, "sidePattern");
            this.f119434b.setSidePattern(sidePattern);
            return this;
        }

        @l
        public final a I(@m String str) {
            this.f119434b.setFloatTag(str);
            return this;
        }

        public final void J() throws Exception {
            if (this.f119434b.getLayoutId() == null && this.f119434b.getLayoutView() == null) {
                b("No layout exception. You need to set up the layout file.");
                return;
            }
            if (this.f119434b.getShowPattern() == y7.a.CURRENT_ACTIVITY) {
                c();
            } else if (z7.c.a(this.f119433a)) {
                c();
            } else {
                g();
            }
        }

        @Override // com.lzf.easyfloat.interfaces.g
        public void a(boolean z10) throws Exception {
            if (z10) {
                c();
            } else {
                b("No permission exception. You need to turn on overlay permissions.");
            }
        }

        @l
        public final a d(boolean z10) {
            this.f119434b.setHasEditText(z10);
            return this;
        }

        @l
        public final a e(@l Function1<? super a.C0988a, Unit> builder) {
            Intrinsics.p(builder, "builder");
            FloatConfig floatConfig = this.f119434b;
            com.lzf.easyfloat.interfaces.a aVar = new com.lzf.easyfloat.interfaces.a();
            aVar.b(builder);
            Unit unit = Unit.f107790a;
            floatConfig.setFloatCallbacks(aVar);
            return this;
        }

        @l
        public final a f(@l com.lzf.easyfloat.interfaces.d callbacks) {
            Intrinsics.p(callbacks, "callbacks");
            this.f119434b.setCallbacks(callbacks);
            return this;
        }

        @l
        public final a h(@m com.lzf.easyfloat.interfaces.c cVar) {
            this.f119434b.setFloatAnimator(cVar);
            return this;
        }

        @JvmOverloads
        @l
        public final a i() {
            n(this, 0, 0, 0, 0, 15, null);
            return this;
        }

        @JvmOverloads
        @l
        public final a j(int i10) {
            n(this, i10, 0, 0, 0, 14, null);
            return this;
        }

        @JvmOverloads
        @l
        public final a k(int i10, int i11) {
            n(this, i10, i11, 0, 0, 12, null);
            return this;
        }

        @JvmOverloads
        @l
        public final a l(int i10, int i11, int i12) {
            n(this, i10, i11, i12, 0, 8, null);
            return this;
        }

        @JvmOverloads
        @l
        public final a m(int i10, int i11, int i12, int i13) {
            this.f119434b.setLeftBorder(i10);
            this.f119434b.setTopBorder(i11);
            this.f119434b.setRightBorder(i12);
            this.f119434b.setBottomBorder(i13);
            return this;
        }

        @l
        public final a o(@l com.lzf.easyfloat.interfaces.b displayHeight) {
            Intrinsics.p(displayHeight, "displayHeight");
            this.f119434b.setDisplayHeight(displayHeight);
            return this;
        }

        @l
        public final a p(boolean z10) {
            this.f119434b.setDragEnable(z10);
            return this;
        }

        @l
        public final a q(@l Class<?>... clazz) {
            Intrinsics.p(clazz, "clazz");
            for (Class<?> cls : clazz) {
                this.f119434b.getFilterSet().add(cls.getName());
                if ((this.f119433a instanceof Activity) && cls.getName().equals(((Activity) this.f119433a).getComponentName().getClassName())) {
                    this.f119434b.setFilterSelf$easyfloat_release(true);
                }
            }
            return this;
        }

        @JvmOverloads
        @l
        public final a r(int i10) {
            u(this, i10, 0, 0, 6, null);
            return this;
        }

        @JvmOverloads
        @l
        public final a s(int i10, int i11) {
            u(this, i10, i11, 0, 4, null);
            return this;
        }

        @JvmOverloads
        @l
        public final a t(int i10, int i11, int i12) {
            this.f119434b.setGravity(i10);
            this.f119434b.setOffsetPair(new Pair(Integer.valueOf(i11), Integer.valueOf(i12)));
            return this;
        }

        @l
        public final a v(boolean z10) {
            this.f119434b.setImmersionStatusBar(z10);
            return this;
        }

        @JvmOverloads
        @l
        public final a w(int i10) {
            A(this, i10, null, 2, null);
            return this;
        }

        @JvmOverloads
        @l
        public final a x(int i10, @m f fVar) {
            this.f119434b.setLayoutId(Integer.valueOf(i10));
            this.f119434b.setInvokeView(fVar);
            return this;
        }

        @JvmOverloads
        @l
        public final a y(@l View layoutView) {
            Intrinsics.p(layoutView, "layoutView");
            z(layoutView, null);
            return this;
        }

        @JvmOverloads
        @l
        public final a z(@l View layoutView, @m f fVar) {
            Intrinsics.p(layoutView, "layoutView");
            this.f119434b.setLayoutView(layoutView);
            this.f119434b.setInvokeView(fVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: w7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EasyFloat.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0017J%\u0010\u001a\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u00112\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001c\u001a\u00020\u00112\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 JE\u0010&\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020!2\b\b\u0002\u0010%\u001a\u00020!H\u0007¢\u0006\u0004\b&\u0010'J%\u0010)\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020(2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b)\u0010*J9\u0010.\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u001a\u0010-\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030,0+\"\u0006\u0012\u0002\b\u00030,H\u0007¢\u0006\u0004\b.\u0010/J%\u00100\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020(2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b0\u0010*J9\u00101\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u001a\u0010-\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030,0+\"\u0006\u0012\u0002\b\u00030,H\u0007¢\u0006\u0004\b1\u0010/J\u001d\u00102\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b2\u0010\u0017¨\u00063"}, d2 = {"Lw7/b$b;", "", "<init>", "()V", "", "tag", "Lcom/lzf/easyfloat/data/FloatConfig;", "q", "(Ljava/lang/String;)Lcom/lzf/easyfloat/data/FloatConfig;", "", "r", "(Ljava/lang/String;)Ljava/util/Set;", "Landroid/content/Context;", "activity", "Lw7/b$a;", "R", "(Landroid/content/Context;)Lw7/b$a;", "", "force", "", "f", "(Ljava/lang/String;Z)Lkotlin/Unit;", "w", "(Ljava/lang/String;)Lkotlin/Unit;", "I", "dragEnable", "i", "(ZLjava/lang/String;)Lkotlin/Unit;", "z", "(Ljava/lang/String;)Z", "Landroid/view/View;", "t", "(Ljava/lang/String;)Landroid/view/View;", "", "x", "y", "width", "height", "P", "(Ljava/lang/String;IIII)Lkotlin/Unit;", "Landroid/app/Activity;", "o", "(Landroid/app/Activity;Ljava/lang/String;)Ljava/lang/Boolean;", "", "Ljava/lang/Class;", "clazz", "k", "(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/Boolean;", "C", "E", "b", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class C1334b {
        private C1334b() {
        }

        public static /* synthetic */ boolean A(C1334b c1334b, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return c1334b.z(str);
        }

        public static /* synthetic */ Boolean D(C1334b c1334b, Activity activity, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = null;
            }
            return c1334b.C(activity, str);
        }

        public static /* synthetic */ Boolean G(C1334b c1334b, String str, Class[] clsArr, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return c1334b.E(str, clsArr);
        }

        public static /* synthetic */ Unit J(C1334b c1334b, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return c1334b.I(str);
        }

        public static /* synthetic */ Unit Q(C1334b c1334b, String str, int i10, int i11, int i12, int i13, int i14, Object obj) {
            int i15;
            int i16;
            int i17;
            int i18;
            C1334b c1334b2;
            String str2;
            if ((i14 & 1) != 0) {
                str = null;
            }
            if ((i14 & 2) != 0) {
                i10 = -1;
            }
            if ((i14 & 4) != 0) {
                i11 = -1;
            }
            if ((i14 & 8) != 0) {
                i12 = -1;
            }
            if ((i14 & 16) != 0) {
                i15 = -1;
                i18 = i11;
                i16 = i12;
                str2 = str;
                i17 = i10;
                c1334b2 = c1334b;
            } else {
                i15 = i13;
                i16 = i12;
                i17 = i10;
                i18 = i11;
                c1334b2 = c1334b;
                str2 = str;
            }
            return c1334b2.P(str2, i17, i18, i16, i15);
        }

        public static /* synthetic */ Unit c(C1334b c1334b, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return c1334b.b(str);
        }

        public static Unit g(C1334b c1334b, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            c1334b.getClass();
            return e.f92913a.c(str, z10);
        }

        public static /* synthetic */ Unit j(C1334b c1334b, boolean z10, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = null;
            }
            return c1334b.i(z10, str);
        }

        public static /* synthetic */ Boolean m(C1334b c1334b, String str, Class[] clsArr, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return c1334b.k(str, clsArr);
        }

        public static /* synthetic */ Boolean p(C1334b c1334b, Activity activity, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = null;
            }
            return c1334b.o(activity, str);
        }

        private final FloatConfig q(String str) {
            com.lzf.easyfloat.core.d dVarE = e.f92913a.e(str);
            if (dVarE == null) {
                return null;
            }
            return dVarE.r();
        }

        private final Set<String> r(String str) {
            FloatConfig floatConfigQ = q(str);
            if (floatConfigQ == null) {
                return null;
            }
            return floatConfigQ.getFilterSet();
        }

        public static /* synthetic */ View u(C1334b c1334b, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return c1334b.t(str);
        }

        public static /* synthetic */ Unit x(C1334b c1334b, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return c1334b.w(str);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Boolean B(@l Activity activity) {
            Intrinsics.p(activity, "activity");
            return C(activity, null);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Boolean C(@l Activity activity, @m String str) {
            Intrinsics.p(activity, "activity");
            Set<String> setR = r(str);
            if (setR == null) {
                return null;
            }
            return Boolean.valueOf(setR.remove(activity.getComponentName().getClassName()));
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Boolean E(@m String str, @l Class<?>... clazz) {
            Intrinsics.p(clazz, "clazz");
            Set<String> setR = r(str);
            if (setR == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(clazz.length);
            for (Class<?> cls : clazz) {
                arrayList.add(cls.getName());
            }
            return Boolean.valueOf(setR.removeAll(arrayList));
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Boolean F(@l Class<?>... clazz) {
            Intrinsics.p(clazz, "clazz");
            return E(null, clazz);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit H() {
            return J(this, null, 1, null);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit I(@m String str) {
            return e.f92913a.i(true, str, true);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit K() {
            return Q(this, null, 0, 0, 0, 0, 31, null);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit L(@m String str) {
            return Q(this, str, 0, 0, 0, 0, 30, null);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit M(@m String str, int i10) {
            return Q(this, str, i10, 0, 0, 0, 28, null);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit N(@m String str, int i10, int i11) {
            return Q(this, str, i10, i11, 0, 0, 24, null);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit O(@m String str, int i10, int i11, int i12) {
            return Q(this, str, i10, i11, i12, 0, 16, null);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit P(@m String str, int i10, int i11, int i12, int i13) {
            com.lzf.easyfloat.core.d dVarE = e.f92913a.e(str);
            if (dVarE == null) {
                return null;
            }
            dVarE.L(i10, i11, i12, i13);
            return Unit.f107790a;
        }

        @JvmStatic
        @l
        public final a R(@l Context activity) {
            Intrinsics.p(activity, "activity");
            if (activity instanceof Activity) {
                return new a(activity);
            }
            Activity activityJ = com.lzf.easyfloat.utils.g.f92975a.j();
            if (activityJ != null) {
                activity = activityJ;
            }
            return new a(activity);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit a() {
            return c(this, null, 1, null);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit b(@m String str) {
            Set<String> setR = r(str);
            if (setR == null) {
                return null;
            }
            setR.clear();
            return Unit.f107790a;
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit d() {
            return g(this, null, false, 3, null);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit e(@m String str) {
            return g(this, str, false, 2, null);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit f(@m String str, boolean z10) {
            return e.f92913a.c(str, z10);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit h(boolean z10) {
            return j(this, z10, null, 2, null);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit i(boolean z10, @m String str) {
            FloatConfig floatConfigQ = q(str);
            if (floatConfigQ == null) {
                return null;
            }
            floatConfigQ.setDragEnable(z10);
            return Unit.f107790a;
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Boolean k(@m String str, @l Class<?>... clazz) {
            Intrinsics.p(clazz, "clazz");
            Set<String> setR = r(str);
            if (setR == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(clazz.length);
            for (Class<?> cls : clazz) {
                arrayList.add(cls.getName());
            }
            return Boolean.valueOf(setR.addAll(arrayList));
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Boolean l(@l Class<?>... clazz) {
            Intrinsics.p(clazz, "clazz");
            return k(null, clazz);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Boolean n(@l Activity activity) {
            Intrinsics.p(activity, "activity");
            return o(activity, null);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Boolean o(@l Activity activity, @m String str) {
            Intrinsics.p(activity, "activity");
            Set<String> setR = r(str);
            if (setR == null) {
                return null;
            }
            String className = activity.getComponentName().getClassName();
            Intrinsics.o(className, "activity.componentName.className");
            return Boolean.valueOf(setR.add(className));
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final View s() {
            return u(this, null, 1, null);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final View t(@m String str) {
            FloatConfig floatConfigQ = q(str);
            if (floatConfigQ == null) {
                return null;
            }
            return floatConfigQ.getLayoutView();
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit v() {
            return x(this, null, 1, null);
        }

        @JvmStatic
        @m
        @JvmOverloads
        public final Unit w(@m String str) {
            return e.f92913a.i(false, str, false);
        }

        @JvmStatic
        @JvmOverloads
        public final boolean y() {
            return A(this, null, 1, null);
        }

        @JvmStatic
        @JvmOverloads
        public final boolean z(@m String str) {
            FloatConfig floatConfigQ = q(str);
            if (floatConfigQ == null) {
                return false;
            }
            return floatConfigQ.isShow();
        }

        public C1334b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit A(@m String str, int i10, int i11) {
        return f119432a.N(str, i10, i11);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit B(@m String str, int i10, int i11, int i12) {
        return f119432a.O(str, i10, i11, i12);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit C(@m String str, int i10, int i11, int i12, int i13) {
        return f119432a.P(str, i10, i11, i12, i13);
    }

    @JvmStatic
    @l
    public static final a D(@l Context context) {
        return f119432a.R(context);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit a() {
        C1334b c1334b = f119432a;
        c1334b.getClass();
        return C1334b.c(c1334b, null, 1, null);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit b(@m String str) {
        return f119432a.b(str);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit c() {
        return f119432a.d();
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit d(@m String str) {
        return f119432a.e(str);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit e(@m String str, boolean z10) {
        f119432a.getClass();
        return e.f92913a.c(str, z10);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit f(boolean z10) {
        C1334b c1334b = f119432a;
        c1334b.getClass();
        return C1334b.j(c1334b, z10, null, 2, null);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit g(boolean z10, @m String str) {
        return f119432a.i(z10, str);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Boolean h(@m String str, @l Class<?>... clsArr) {
        return f119432a.k(str, clsArr);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Boolean i(@l Class<?>... clsArr) {
        return f119432a.l(clsArr);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Boolean j(@l Activity activity) {
        return f119432a.n(activity);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Boolean k(@l Activity activity, @m String str) {
        return f119432a.o(activity, str);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final View l() {
        C1334b c1334b = f119432a;
        c1334b.getClass();
        return C1334b.u(c1334b, null, 1, null);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final View m(@m String str) {
        return f119432a.t(str);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit n() {
        C1334b c1334b = f119432a;
        c1334b.getClass();
        return C1334b.x(c1334b, null, 1, null);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit o(@m String str) {
        return f119432a.w(str);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean p() {
        C1334b c1334b = f119432a;
        c1334b.getClass();
        return C1334b.A(c1334b, null, 1, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean q(@m String str) {
        return f119432a.z(str);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Boolean r(@l Activity activity) {
        return f119432a.B(activity);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Boolean s(@l Activity activity, @m String str) {
        return f119432a.C(activity, str);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Boolean t(@m String str, @l Class<?>... clsArr) {
        return f119432a.E(str, clsArr);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Boolean u(@l Class<?>... clsArr) {
        return f119432a.F(clsArr);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit v() {
        C1334b c1334b = f119432a;
        c1334b.getClass();
        return C1334b.J(c1334b, null, 1, null);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit w(@m String str) {
        return f119432a.I(str);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit x() {
        return f119432a.K();
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit y(@m String str) {
        return f119432a.L(str);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit z(@m String str, int i10) {
        return f119432a.M(str, i10);
    }
}