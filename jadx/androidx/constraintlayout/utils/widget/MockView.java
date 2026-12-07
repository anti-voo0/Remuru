package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.o0;
import androidx.constraintlayout.widget.h;

/* JADX INFO: loaded from: classes2.dex */
public class MockView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f40814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f40815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f40816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f40817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f40818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f40819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Rect f40820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f40821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f40822i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f40823j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f40824k;

    public MockView(Context context) {
        super(context);
        this.f40814a = new Paint();
        this.f40815b = new Paint();
        this.f40816c = new Paint();
        this.f40817d = true;
        this.f40818e = true;
        this.f40819f = null;
        this.f40820g = new Rect();
        this.f40821h = Color.argb(255, 0, 0, 0);
        this.f40822i = Color.argb(255, 200, 200, 200);
        this.f40823j = Color.argb(255, 50, 50, 50);
        this.f40824k = 4;
        a(context, null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.c.Cc);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.Ec) {
                    this.f40819f = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == h.c.Hc) {
                    this.f40817d = typedArrayObtainStyledAttributes.getBoolean(index, this.f40817d);
                } else if (index == h.c.Dc) {
                    this.f40821h = typedArrayObtainStyledAttributes.getColor(index, this.f40821h);
                } else if (index == h.c.Fc) {
                    this.f40823j = typedArrayObtainStyledAttributes.getColor(index, this.f40823j);
                } else if (index == h.c.Gc) {
                    this.f40822i = typedArrayObtainStyledAttributes.getColor(index, this.f40822i);
                } else if (index == h.c.Ic) {
                    this.f40818e = typedArrayObtainStyledAttributes.getBoolean(index, this.f40818e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f40819f == null) {
            try {
                this.f40819f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.f40814a.setColor(this.f40821h);
        this.f40814a.setAntiAlias(true);
        this.f40815b.setColor(this.f40822i);
        this.f40815b.setAntiAlias(true);
        this.f40816c.setColor(this.f40823j);
        this.f40824k = Math.round((getResources().getDisplayMetrics().xdpi / 160.0f) * this.f40824k);
    }

    @Override // android.view.View
    public void onDraw(@o0 Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f40817d) {
            width--;
            height--;
            float f10 = width;
            float f11 = height;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, 0.0f, f10, f11, this.f40814a);
            canvas2.drawLine(0.0f, f11, f10, 0.0f, this.f40814a);
            canvas2.drawLine(0.0f, 0.0f, f10, 0.0f, this.f40814a);
            canvas2.drawLine(f10, 0.0f, f10, f11, this.f40814a);
            canvas2.drawLine(f10, f11, 0.0f, f11, this.f40814a);
            canvas2.drawLine(0.0f, f11, 0.0f, 0.0f, this.f40814a);
        } else {
            canvas2 = canvas;
        }
        String str = this.f40819f;
        if (str == null || !this.f40818e) {
            return;
        }
        this.f40815b.getTextBounds(str, 0, str.length(), this.f40820g);
        float fWidth = (width - this.f40820g.width()) / 2.0f;
        float fHeight = ((height - this.f40820g.height()) / 2.0f) + this.f40820g.height();
        this.f40820g.offset((int) fWidth, (int) fHeight);
        Rect rect = this.f40820g;
        int i10 = rect.left;
        int i11 = this.f40824k;
        rect.set(i10 - i11, rect.top - i11, rect.right + i11, rect.bottom + i11);
        canvas2.drawRect(this.f40820g, this.f40816c);
        canvas2.drawText(this.f40819f, fWidth, fHeight, this.f40815b);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40814a = new Paint();
        this.f40815b = new Paint();
        this.f40816c = new Paint();
        this.f40817d = true;
        this.f40818e = true;
        this.f40819f = null;
        this.f40820g = new Rect();
        this.f40821h = Color.argb(255, 0, 0, 0);
        this.f40822i = Color.argb(255, 200, 200, 200);
        this.f40823j = Color.argb(255, 50, 50, 50);
        this.f40824k = 4;
        a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40814a = new Paint();
        this.f40815b = new Paint();
        this.f40816c = new Paint();
        this.f40817d = true;
        this.f40818e = true;
        this.f40819f = null;
        this.f40820g = new Rect();
        this.f40821h = Color.argb(255, 0, 0, 0);
        this.f40822i = Color.argb(255, 200, 200, 200);
        this.f40823j = Color.argb(255, 50, 50, 50);
        this.f40824k = 4;
        a(context, attributeSet);
    }
}