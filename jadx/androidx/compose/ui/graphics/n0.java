package androidx.compose.ui.graphics;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.graphics.layer.view.DrawChildContainer;
import androidx.compose.ui.graphics.layer.view.ViewLayerContainer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidGraphicsContext.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 12\u00020\u0001:\u0002\u001a$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010/¨\u00062"}, d2 = {"Landroidx/compose/ui/graphics/n0;", "Landroidx/compose/ui/graphics/f3;", "Landroid/view/ViewGroup;", "ownerView", "<init>", "(Landroid/view/ViewGroup;)V", "", "i", "()V", "Landroid/content/Context;", "context", "l", "(Landroid/content/Context;)V", "m", "Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;", "k", "(Landroid/view/ViewGroup;)Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;", "Landroid/view/View;", "view", "", "j", "(Landroid/view/View;)J", "Landroidx/compose/ui/graphics/layer/c;", "b", "()Landroidx/compose/ui/graphics/layer/c;", "layer", "c", "(Landroidx/compose/ui/graphics/layer/c;)V", "a", "Landroid/view/ViewGroup;", "", "Ljava/lang/Object;", "lock", "Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;", "viewLayerContainer", "", "d", "Z", "componentCallbackRegistered", "Landroidx/compose/ui/graphics/shadow/m;", "e", "Landroidx/compose/ui/graphics/shadow/m;", "shadowCache", "Landroid/content/ComponentCallbacks2;", "f", "Landroid/content/ComponentCallbacks2;", "componentCallback", "()Landroidx/compose/ui/graphics/shadow/m;", "shadowContext", "g", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidGraphicsContext.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidGraphicsContext.android.kt\nandroidx/compose/ui/graphics/AndroidGraphicsContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1#2:180\n*E\n"})
final class n0 implements f3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final c f32770g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f32771h = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ViewGroup f32772a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private DrawChildContainer f32774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f32775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.shadow.m f32776e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Object f32773b = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final ComponentCallbacks2 f32777f = new a();

    /* JADX INFO: compiled from: AndroidGraphicsContext.android.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/compose/ui/graphics/n0$a", "Landroid/content/ComponentCallbacks2;", "Landroid/content/res/Configuration;", "newConfig", "", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "", "level", "onTrimMemory", "(I)V", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements ComponentCallbacks2 {
        a() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
            if (i10 >= 40) {
                n0.this.i();
            }
        }
    }

    /* JADX INFO: compiled from: AndroidGraphicsContext.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/ui/graphics/n0$b", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            n0.this.l(view.getContext());
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            n0.this.m(view.getContext());
            n0.this.i();
        }
    }

    /* JADX INFO: compiled from: AndroidGraphicsContext.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/graphics/n0$c;", "", "<init>", "()V", "", "isRenderNodeCompatible", "Z", "a", "()Z", "b", "(Z)V", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private c() {
        }

        public final boolean a() {
            return n0.f32771h;
        }

        public final void b(boolean z10) {
            n0.f32771h = z10;
        }

        public c(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: AndroidGraphicsContext.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/n0$d;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "a", "(Landroid/view/View;)J", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.annotation.x0(29)
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final d f32780a = new d();

        private d() {
        }

        @JvmStatic
        public static final long a(@qd.l View view) {
            return view.getUniqueDrawingId();
        }
    }

    public n0(@qd.l ViewGroup viewGroup) {
        this.f32772a = viewGroup;
        if (viewGroup.isAttachedToWindow()) {
            l(viewGroup.getContext());
        }
        viewGroup.addOnAttachStateChangeListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        androidx.compose.ui.graphics.shadow.m mVar = this.f32776e;
        if (mVar != null) {
            mVar.a();
        }
        this.f32776e = null;
    }

    private final long j(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return view.getUniqueDrawingId();
        }
        return -1L;
    }

    private final DrawChildContainer k(ViewGroup viewGroup) {
        DrawChildContainer drawChildContainer = this.f32774c;
        if (drawChildContainer != null) {
            return drawChildContainer;
        }
        ViewLayerContainer viewLayerContainer = new ViewLayerContainer(viewGroup.getContext());
        viewGroup.addView(viewLayerContainer);
        this.f32774c = viewLayerContainer;
        return viewLayerContainer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(Context context) {
        if (this.f32775d) {
            return;
        }
        context.getApplicationContext().registerComponentCallbacks(this.f32777f);
        this.f32775d = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(Context context) {
        if (this.f32775d) {
            context.getApplicationContext().unregisterComponentCallbacks(this.f32777f);
            this.f32775d = false;
        }
    }

    @Override // androidx.compose.ui.graphics.f3
    @qd.l
    public androidx.compose.ui.graphics.shadow.m a() {
        androidx.compose.ui.graphics.shadow.m mVar = this.f32776e;
        if (mVar != null) {
            return mVar;
        }
        androidx.compose.ui.graphics.shadow.m mVarA = androidx.compose.ui.graphics.shadow.b.a();
        this.f32776e = mVarA;
        return mVarA;
    }

    @Override // androidx.compose.ui.graphics.f3
    @qd.l
    public androidx.compose.ui.graphics.layer.c b() {
        androidx.compose.ui.graphics.layer.d f0Var;
        androidx.compose.ui.graphics.layer.c cVar;
        synchronized (this.f32773b) {
            try {
                long j10 = j(this.f32772a);
                if (Build.VERSION.SDK_INT >= 29) {
                    f0Var = new androidx.compose.ui.graphics.layer.e0(j10, null, null, 6, null);
                } else if (f32771h) {
                    try {
                        f0Var = new androidx.compose.ui.graphics.layer.f(this.f32772a, j10, null, null, 12, null);
                    } catch (Throwable unused) {
                        f32771h = false;
                        f0Var = new androidx.compose.ui.graphics.layer.f0(k(this.f32772a), j10, null, null, 12, null);
                    }
                } else {
                    f0Var = new androidx.compose.ui.graphics.layer.f0(k(this.f32772a), j10, null, null, 12, null);
                }
                cVar = new androidx.compose.ui.graphics.layer.c(f0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    @Override // androidx.compose.ui.graphics.f3
    public void c(@qd.l androidx.compose.ui.graphics.layer.c cVar) {
        synchronized (this.f32773b) {
            cVar.S();
            Unit unit = Unit.f107790a;
        }
    }
}