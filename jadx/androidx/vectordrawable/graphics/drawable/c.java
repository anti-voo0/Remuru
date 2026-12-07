package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u;
import androidx.annotation.v;
import androidx.annotation.x0;
import androidx.core.content.res.n;
import androidx.vectordrawable.graphics.drawable.b;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends h implements androidx.vectordrawable.graphics.drawable.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f63775i = "AnimatedVDCompat";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f63776j = "animated-vector";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f63777k = "target";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final boolean f63778l = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final C0618c f63779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f63780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArgbEvaluator f63781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f63782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Animator.AnimatorListener f63783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<b.a> f63784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Drawable.Callback f63785h;

    /* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
    class a implements Drawable.Callback {
        a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            c.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            c.this.scheduleSelf(runnable, j10);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            c.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(c.this.f63784g);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b.a) arrayList.get(i10)).b(c.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(c.this.f63784g);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b.a) arrayList.get(i10)).c(c.this);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
    private static class C0618c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        i f63789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        AnimatorSet f63790c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList<Animator> f63791d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.collection.a<Animator, String> f63792e;

        C0618c(Context context, C0618c c0618c, Drawable.Callback callback, Resources resources) {
            if (c0618c != null) {
                this.f63788a = c0618c.f63788a;
                i iVar = c0618c.f63789b;
                if (iVar != null) {
                    Drawable.ConstantState constantState = iVar.getConstantState();
                    if (resources != null) {
                        this.f63789b = (i) constantState.newDrawable(resources);
                    } else {
                        this.f63789b = (i) constantState.newDrawable();
                    }
                    i iVar2 = (i) this.f63789b.mutate();
                    this.f63789b = iVar2;
                    iVar2.setCallback(callback);
                    this.f63789b.setBounds(c0618c.f63789b.getBounds());
                    this.f63789b.n(false);
                }
                ArrayList<Animator> arrayList = c0618c.f63791d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f63791d = new ArrayList<>(size);
                    this.f63792e = new androidx.collection.a<>(size);
                    for (int i10 = 0; i10 < size; i10++) {
                        Animator animator = c0618c.f63791d.get(i10);
                        Animator animatorClone = animator.clone();
                        String str = c0618c.f63792e.get(animator);
                        animatorClone.setTarget(this.f63789b.i(str));
                        this.f63791d.add(animatorClone);
                        this.f63792e.put(animatorClone, str);
                    }
                    a();
                }
            }
        }

        public void a() {
            if (this.f63790c == null) {
                this.f63790c = new AnimatorSet();
            }
            this.f63790c.playTogether(this.f63791d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f63788a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    /* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
    @x0(23)
    static class e {
        private e() {
        }

        @u
        static void a(Object obj) {
            ((AnimatedVectorDrawable) obj).clearAnimationCallbacks();
        }

        @u
        static void b(Object obj, Object obj2) {
            ((AnimatedVectorDrawable) obj).registerAnimationCallback((Animatable2.AnimationCallback) obj2);
        }

        @u
        static boolean c(Object obj, Object obj2) {
            return ((AnimatedVectorDrawable) obj).unregisterAnimationCallback((Animatable2.AnimationCallback) obj2);
        }
    }

    private c(@q0 Context context, @q0 C0618c c0618c, @q0 Resources resources) {
        this.f63781d = null;
        this.f63783f = null;
        this.f63784g = null;
        this.f63785h = new a();
        this.f63780c = context;
        if (c0618c != null) {
            this.f63779b = c0618c;
        } else {
            this.f63779b = new C0618c();
        }
    }

    public static void a(@q0 Drawable drawable) {
        if (drawable instanceof Animatable) {
            e.a(drawable);
        }
    }

    @q0
    public static c e(@o0 Context context, @v int i10) {
        c cVar = new c(context, null, null);
        Drawable drawableG = androidx.core.content.res.i.g(context.getResources(), i10, context.getTheme());
        drawableG.setCallback(cVar.f63785h);
        cVar.f63782e = new d(drawableG.getConstantState());
        cVar.f63809a = drawableG;
        return cVar;
    }

    @o0
    public static c f(@o0 Context context, @o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
        c cVar = new c(context, null, null);
        cVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return cVar;
    }

    public static void g(@q0 Drawable drawable, @q0 b.a aVar) {
        if (drawable == null || aVar == null || !(drawable instanceof Animatable)) {
            return;
        }
        e.b((AnimatedVectorDrawable) drawable, aVar.a());
    }

    @x0(23)
    private static void h(@o0 AnimatedVectorDrawable animatedVectorDrawable, @o0 b.a aVar) {
        e.b(animatedVectorDrawable, aVar.a());
    }

    private void i() {
        Animator.AnimatorListener animatorListener = this.f63783f;
        if (animatorListener != null) {
            this.f63779b.f63790c.removeListener(animatorListener);
            this.f63783f = null;
        }
    }

    private void j(String str, Animator animator) {
        animator.setTarget(this.f63779b.f63789b.i(str));
        C0618c c0618c = this.f63779b;
        if (c0618c.f63791d == null) {
            c0618c.f63791d = new ArrayList<>();
            this.f63779b.f63792e = new androidx.collection.a<>();
        }
        this.f63779b.f63791d.add(animator);
        this.f63779b.f63792e.put(animator, str);
    }

    private void k(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i10 = 0; i10 < childAnimations.size(); i10++) {
                k(childAnimations.get(i10));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.f63781d == null) {
                    this.f63781d = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f63781d);
            }
        }
    }

    public static boolean l(@q0 Drawable drawable, @q0 b.a aVar) {
        if (drawable == null || aVar == null || !(drawable instanceof Animatable)) {
            return false;
        }
        return e.c((AnimatedVectorDrawable) drawable, aVar.a());
    }

    @x0(23)
    private static boolean m(AnimatedVectorDrawable animatedVectorDrawable, b.a aVar) {
        return e.c(animatedVectorDrawable, aVar.a());
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public void applyTheme(@o0 Resources.Theme theme) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    public boolean b(@q0 b.a aVar) {
        if (aVar == null) {
            return false;
        }
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            e.c((AnimatedVectorDrawable) drawable, aVar.a());
        }
        ArrayList<b.a> arrayList = this.f63784g;
        if (arrayList == null) {
            return false;
        }
        boolean zRemove = arrayList.remove(aVar);
        if (this.f63784g.size() == 0) {
            i();
        }
        return zRemove;
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    public void c(@q0 b.a aVar) {
        if (aVar == null) {
            return;
        }
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            e.b((AnimatedVectorDrawable) drawable, aVar.a());
            return;
        }
        if (this.f63784g == null) {
            this.f63784g = new ArrayList<>();
        }
        if (this.f63784g.contains(aVar)) {
            return;
        }
        this.f63784g.add(aVar);
        if (this.f63783f == null) {
            this.f63783f = new b();
        }
        this.f63779b.f63790c.addListener(this.f63783f);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    @SuppressLint({"NewApi"})
    public void d() {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            e.a(drawable);
            return;
        }
        i();
        ArrayList<b.a> arrayList = this.f63784g;
        if (arrayList == null) {
            return;
        }
        arrayList.clear();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f63779b.f63789b.draw(canvas);
        if (this.f63779b.f63790c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.getAlpha() : this.f63779b.f63789b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f63779b.f63788a;
    }

    @Override // android.graphics.drawable.Drawable
    @q0
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.getColorFilter() : this.f63779b.f63789b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    @q0
    public Drawable.ConstantState getConstantState() {
        if (this.f63809a != null) {
            return new d(this.f63809a.getConstantState());
        }
        return null;
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f63779b.f63789b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f63779b.f63789b.getIntrinsicWidth();
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.getOpacity() : this.f63779b.f63789b.getOpacity();
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(@o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayS = n.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.M);
                    int resourceId = typedArrayS.getResourceId(0, 0);
                    if (resourceId != 0) {
                        i iVarE = i.e(resources, resourceId, theme);
                        iVarE.n(false);
                        iVarE.setCallback(this.f63785h);
                        i iVar = this.f63779b.f63789b;
                        if (iVar != null) {
                            iVar.setCallback(null);
                        }
                        this.f63779b.f63789b = iVarE;
                    }
                    typedArrayS.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, androidx.vectordrawable.graphics.drawable.a.O);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f63780c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        j(string, AnimatorInflater.loadAnimator(context, resourceId2));
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f63779b.a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.isAutoMirrored() : this.f63779b.f63789b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    @SuppressLint({"NewApi"})
    public boolean isRunning() {
        Drawable drawable = this.f63809a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f63779b.f63790c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.isStateful() : this.f63779b.f63789b.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    @o0
    public Drawable mutate() {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f63779b.f63789b.setBounds(rect);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.setLevel(i10) : this.f63779b.f63789b.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.setState(iArr) : this.f63779b.f63789b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.f63779b.f63789b.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.setAutoMirrored(z10);
        } else {
            this.f63779b.f63789b.setAutoMirrored(z10);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTint(int i10) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            androidx.core.graphics.drawable.c.n(drawable, i10);
        } else {
            this.f63779b.f63789b.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTintList(@q0 ColorStateList colorStateList) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            androidx.core.graphics.drawable.c.o(drawable, colorStateList);
        } else {
            this.f63779b.f63789b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTintMode(@q0 PorterDuff.Mode mode) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            androidx.core.graphics.drawable.c.p(drawable, mode);
        } else {
            this.f63779b.f63789b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.f63779b.f63789b.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    @SuppressLint({"NewApi"})
    public void start() {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f63779b.f63790c.isStarted()) {
                return;
            }
            this.f63779b.f63790c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    @SuppressLint({"NewApi"})
    public void stop() {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f63779b.f63790c.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@q0 ColorFilter colorFilter) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f63779b.f63789b.setColorFilter(colorFilter);
        }
    }

    /* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
    @x0(24)
    private static class d extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f63793a;

        d(Drawable.ConstantState constantState) {
            this.f63793a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f63793a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f63793a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            c cVar = new c();
            Drawable drawableNewDrawable = this.f63793a.newDrawable();
            cVar.f63809a = drawableNewDrawable;
            drawableNewDrawable.setCallback(cVar.f63785h);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            c cVar = new c();
            Drawable drawableNewDrawable = this.f63793a.newDrawable(resources);
            cVar.f63809a = drawableNewDrawable;
            drawableNewDrawable.setCallback(cVar.f63785h);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            c cVar = new c();
            Drawable drawableNewDrawable = this.f63793a.newDrawable(resources, theme);
            cVar.f63809a = drawableNewDrawable;
            drawableNewDrawable.setCallback(cVar.f63785h);
            return cVar;
        }
    }

    c() {
        this(null, null, null);
    }

    private c(@q0 Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(@o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}