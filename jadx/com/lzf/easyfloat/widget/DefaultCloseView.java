package com.lzf.easyfloat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.lzf.easyfloat.interfaces.h;
import com.lzf.easyfloat.utils.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;
import w7.d;

/* JADX INFO: compiled from: DefaultCloseView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010#R\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010#R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010)R\u0016\u0010-\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010,R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010/R\u0016\u00102\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010;\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010>\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010/R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lcom/lzf/easyfloat/widget/DefaultCloseView;", "Lcom/lzf/easyfloat/widget/BaseSwitchView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "d", "(Landroid/util/AttributeSet;)V", "e", "()V", "Landroid/view/MotionEvent;", "event", "", "f", "(Landroid/view/MotionEvent;)Z", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Lcom/lzf/easyfloat/interfaces/h;", "listener", "b", "(Landroid/view/MotionEvent;Lcom/lzf/easyfloat/interfaces/h;)V", "a", "I", "normalColor", "inRangeColor", "c", "shapeType", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "path", "", "F", "width", "g", "height", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "rectF", "Landroid/graphics/Region;", "i", "Landroid/graphics/Region;", "region", "j", "totalRegion", "k", "Z", "inRange", "l", "zoomSize", "m", "Lcom/lzf/easyfloat/interfaces/h;", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DefaultCloseView extends BaseSwitchView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f92991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f92992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f92993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f92994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private Path f92995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f92996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f92997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private RectF f92998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    private Region f92999i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    private final Region f93000j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f93001k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f93002l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @m
    private h f93003m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DefaultCloseView(@l Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.p(context, "context");
    }

    private final void d(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, d.f.f119481g, 0, 0);
        this.f92991a = typedArrayObtainStyledAttributes.getColor(d.f.f119484j, this.f92991a);
        this.f92992b = typedArrayObtainStyledAttributes.getColor(d.f.f119483i, this.f92992b);
        this.f92993c = typedArrayObtainStyledAttributes.getInt(d.f.f119482h, this.f92993c);
        this.f93002l = typedArrayObtainStyledAttributes.getDimension(d.f.f119485k, this.f93002l);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void e() {
        Paint paint = new Paint();
        paint.setColor(this.f92991a);
        paint.setStrokeWidth(10.0f);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Unit unit = Unit.f107790a;
        this.f92994d = paint;
    }

    private final boolean f(MotionEvent motionEvent) {
        h hVar;
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        boolean zContains = this.f92999i.contains(((int) motionEvent.getRawX()) - iArr[0], ((int) motionEvent.getRawY()) - iArr[1]);
        if (zContains != this.f93001k) {
            this.f93001k = zContains;
            invalidate();
        }
        h hVar2 = this.f93003m;
        if (hVar2 != null) {
            hVar2.a(zContains, this);
        }
        if (motionEvent.getAction() == 1 && zContains && (hVar = this.f93003m) != null) {
            hVar.b();
        }
        return zContains;
    }

    @Override // com.lzf.easyfloat.widget.BaseSwitchView
    public void a() {
    }

    @Override // com.lzf.easyfloat.widget.BaseSwitchView
    public void b(@l MotionEvent event, @m h hVar) {
        Intrinsics.p(event, "event");
        this.f93003m = hVar;
        f(event);
    }

    @Override // android.view.View
    protected void onDraw(@m Canvas canvas) {
        this.f92995e.reset();
        if (this.f93001k) {
            Paint paint = this.f92994d;
            if (paint == null) {
                Intrinsics.S("paint");
                throw null;
            }
            paint.setColor(this.f92992b);
            int i10 = this.f92993c;
            if (i10 == 0) {
                this.f92998h.set(getPaddingLeft(), 0.0f, this.f92996f - getPaddingRight(), this.f92997g * 2);
                this.f92995e.addOval(this.f92998h, Path.Direction.CW);
            } else if (i10 == 1) {
                this.f92998h.set(getPaddingLeft(), 0.0f, this.f92996f - getPaddingRight(), this.f92997g);
                this.f92995e.addRect(this.f92998h, Path.Direction.CW);
            } else if (i10 == 2) {
                Path path = this.f92995e;
                float f10 = this.f92996f / 2;
                float f11 = this.f92997g;
                path.addCircle(f10, f11, f11, Path.Direction.CW);
            }
        } else {
            Paint paint2 = this.f92994d;
            if (paint2 == null) {
                Intrinsics.S("paint");
                throw null;
            }
            paint2.setColor(this.f92991a);
            int i11 = this.f92993c;
            if (i11 == 0) {
                RectF rectF = this.f92998h;
                float paddingLeft = getPaddingLeft();
                float f12 = this.f93002l;
                float paddingRight = this.f92996f - getPaddingRight();
                float f13 = this.f93002l;
                rectF.set(paddingLeft + f12, f12, paddingRight - f13, (this.f92997g - f13) * 2);
                this.f92995e.addOval(this.f92998h, Path.Direction.CW);
                Region region = this.f93000j;
                int paddingLeft2 = getPaddingLeft();
                float f14 = this.f93002l;
                region.set(paddingLeft2 + ((int) f14), (int) f14, (int) ((this.f92996f - getPaddingRight()) - this.f93002l), (int) this.f92997g);
            } else if (i11 == 1) {
                this.f92998h.set(getPaddingLeft(), this.f93002l, this.f92996f - getPaddingRight(), this.f92997g);
                this.f92995e.addRect(this.f92998h, Path.Direction.CW);
                this.f93000j.set(getPaddingLeft(), (int) this.f93002l, ((int) this.f92996f) - getPaddingRight(), (int) this.f92997g);
            } else if (i11 == 2) {
                Path path2 = this.f92995e;
                float f15 = this.f92996f / 2;
                float f16 = this.f92997g;
                path2.addCircle(f15, f16, f16 - this.f93002l, Path.Direction.CW);
                this.f93000j.set(0, (int) this.f93002l, (int) this.f92996f, (int) this.f92997g);
            }
            this.f92999i.setPath(this.f92995e, this.f93000j);
        }
        if (canvas != null) {
            Path path3 = this.f92995e;
            Paint paint3 = this.f92994d;
            if (paint3 == null) {
                Intrinsics.S("paint");
                throw null;
            }
            canvas.drawPath(path3, paint3);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f92996f = i10;
        this.f92997g = i11;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DefaultCloseView(@l Context context, @m AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.p(context, "context");
    }

    public /* synthetic */ DefaultCloseView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DefaultCloseView(@l Context context, @m AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.p(context, "context");
        this.f92991a = Color.parseColor("#99000000");
        this.f92992b = Color.parseColor("#99FF0000");
        this.f92995e = new Path();
        this.f92998h = new RectF();
        this.f92999i = new Region();
        this.f93000j = new Region();
        this.f93002l = b.f92955a.a(context, 4.0f);
        if (attributeSet != null) {
            d(attributeSet);
        }
        e();
        setWillNotDraw(false);
    }
}