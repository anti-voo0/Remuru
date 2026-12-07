package com.lzf.easyfloat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.lzf.easyfloat.interfaces.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: DefaultAddView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010)R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010-R\u0014\u00100\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00103\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00067"}, d2 = {"Lcom/lzf/easyfloat/widget/DefaultAddView;", "Lcom/lzf/easyfloat/widget/BaseSwitchView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "d", "()V", "Landroid/view/MotionEvent;", "event", "", "e", "(Landroid/view/MotionEvent;)Z", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Lcom/lzf/easyfloat/interfaces/h;", "listener", "b", "(Landroid/view/MotionEvent;Lcom/lzf/easyfloat/interfaces/h;)V", "Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "path", "", "c", "F", "width", "height", "Landroid/graphics/Region;", "Landroid/graphics/Region;", "region", "f", "totalRegion", "g", "Z", "inRange", "zoomSize", "i", "Lcom/lzf/easyfloat/interfaces/h;", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DefaultAddView extends BaseSwitchView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f92982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private Path f92983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f92984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f92985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private Region f92986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final Region f92987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f92988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f92989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m
    private h f92990i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DefaultAddView(@l Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.p(context, "context");
    }

    private final void d() {
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#AA000000"));
        paint.setStrokeWidth(10.0f);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Unit unit = Unit.f107790a;
        this.f92982a = paint;
    }

    private final boolean e(MotionEvent motionEvent) {
        h hVar;
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        boolean zContains = this.f92986e.contains(((int) motionEvent.getRawX()) - iArr[0], ((int) motionEvent.getRawY()) - iArr[1]);
        if (zContains != this.f92988g) {
            this.f92988g = zContains;
            invalidate();
        }
        h hVar2 = this.f92990i;
        if (hVar2 != null) {
            hVar2.a(zContains, this);
        }
        if (motionEvent.getAction() == 1 && zContains && (hVar = this.f92990i) != null) {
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
        this.f92990i = hVar;
        e(event);
    }

    @Override // android.view.View
    protected void onDraw(@m Canvas canvas) {
        this.f92983b.reset();
        if (this.f92988g) {
            Path path = this.f92983b;
            float f10 = this.f92984c;
            float f11 = this.f92985d;
            path.addCircle(f10, f11, Math.min(f10, f11), Path.Direction.CW);
        } else {
            Path path2 = this.f92983b;
            float f12 = this.f92984c;
            float f13 = this.f92985d;
            path2.addCircle(f12, f13, Math.min(f12, f13) - this.f92989h, Path.Direction.CW);
            Region region = this.f92987f;
            float f14 = this.f92989h;
            region.set((int) f14, (int) f14, (int) this.f92984c, (int) this.f92985d);
            this.f92986e.setPath(this.f92983b, this.f92987f);
        }
        if (canvas != null) {
            Path path3 = this.f92983b;
            Paint paint = this.f92982a;
            if (paint == null) {
                Intrinsics.S("paint");
                throw null;
            }
            canvas.drawPath(path3, paint);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f92984c = i10;
        this.f92985d = i11;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DefaultAddView(@l Context context, @m AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.p(context, "context");
    }

    public /* synthetic */ DefaultAddView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DefaultAddView(@l Context context, @m AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.p(context, "context");
        this.f92983b = new Path();
        this.f92986e = new Region();
        this.f92987f = new Region();
        this.f92989h = 18.0f;
        d();
        setWillNotDraw(false);
    }
}