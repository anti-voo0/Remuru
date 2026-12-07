package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.c;
import androidx.constraintlayout.motion.widget.f;
import androidx.constraintlayout.motion.widget.g;
import androidx.constraintlayout.motion.widget.j;
import androidx.constraintlayout.motion.widget.o;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.h;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class MotionEffect extends MotionHelper {
    public static final int A = 2;
    public static final int B = 3;
    private static final int C = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f40198w = "FadeMove";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f40199x = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f40200y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f40201z = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f40202o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f40203p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f40204q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f40205r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f40206s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f40207t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f40208u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f40209v;

    public MotionEffect(Context context) {
        super(context);
        this.f40202o = 0.1f;
        this.f40203p = 49;
        this.f40204q = 50;
        this.f40205r = 0;
        this.f40206s = 0;
        this.f40207t = true;
        this.f40208u = -1;
        this.f40209v = -1;
    }

    private void S(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.c.Uc);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.Yc) {
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f40203p);
                    this.f40203p = i11;
                    this.f40203p = Math.max(Math.min(i11, 99), 0);
                } else if (index == h.c.Wc) {
                    int i12 = typedArrayObtainStyledAttributes.getInt(index, this.f40204q);
                    this.f40204q = i12;
                    this.f40204q = Math.max(Math.min(i12, 99), 0);
                } else if (index == h.c.f41599ad) {
                    this.f40205r = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f40205r);
                } else if (index == h.c.f41614bd) {
                    this.f40206s = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f40206s);
                } else if (index == h.c.Vc) {
                    this.f40202o = typedArrayObtainStyledAttributes.getFloat(index, this.f40202o);
                } else if (index == h.c.Xc) {
                    this.f40209v = typedArrayObtainStyledAttributes.getInt(index, this.f40209v);
                } else if (index == h.c.Zc) {
                    this.f40207t = typedArrayObtainStyledAttributes.getBoolean(index, this.f40207t);
                } else if (index == h.c.f41629cd) {
                    this.f40208u = typedArrayObtainStyledAttributes.getResourceId(index, this.f40208u);
                }
            }
            int i13 = this.f40203p;
            int i14 = this.f40204q;
            if (i13 == i14) {
                if (i13 > 0) {
                    this.f40203p = i13 - 1;
                } else {
                    this.f40204q = i14 + 1;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0179, code lost:
    
        if (r14 == 0.0f) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x018f, code lost:
    
        if (r14 == 0.0f) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a0, code lost:
    
        if (r15 == 0.0f) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01dc  */
    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(MotionLayout motionLayout, HashMap<View, o> map) {
        f gVar;
        f gVar2;
        f gVar3;
        int i10;
        int i11;
        int i12;
        HashMap<View, o> map2 = map;
        View[] viewArrA = A((ConstraintLayout) getParent());
        if (viewArrA == null) {
            c.f();
            return;
        }
        f gVar4 = new g();
        f gVar5 = new g();
        gVar4.j("alpha", Float.valueOf(this.f40202o));
        gVar5.j("alpha", Float.valueOf(this.f40202o));
        gVar4.h(this.f40203p);
        gVar5.h(this.f40204q);
        j jVar = new j();
        jVar.h(this.f40203p);
        jVar.A(0);
        jVar.j("percentX", 0);
        jVar.j("percentY", 0);
        j jVar2 = new j();
        jVar2.h(this.f40204q);
        jVar2.A(0);
        int i13 = 1;
        jVar2.j("percentX", 1);
        jVar2.j("percentY", 1);
        f gVar6 = null;
        if (this.f40205r > 0) {
            gVar = new g();
            gVar2 = new g();
            gVar.j("translationX", Integer.valueOf(this.f40205r));
            gVar.h(this.f40204q);
            gVar2.j("translationX", 0);
            gVar2.h(this.f40204q - 1);
        } else {
            gVar = null;
            gVar2 = null;
        }
        if (this.f40206s > 0) {
            gVar6 = new g();
            gVar3 = new g();
            gVar6.j("translationY", Integer.valueOf(this.f40206s));
            gVar6.h(this.f40204q);
            gVar3.j("translationY", 0);
            gVar3.h(this.f40204q - 1);
        } else {
            gVar3 = null;
        }
        int i14 = this.f40209v;
        if (i14 == -1) {
            int[] iArr = new int[4];
            i10 = 3;
            i11 = 2;
            for (View view : viewArrA) {
                o oVar = map2.get(view);
                if (oVar != null) {
                    float fT = oVar.t() - oVar.G();
                    float fU = oVar.u() - oVar.H();
                    if (fU < 0.0f) {
                        iArr[1] = iArr[1] + 1;
                    }
                    if (fU > 0.0f) {
                        iArr[0] = iArr[0] + 1;
                    }
                    if (fT > 0.0f) {
                        iArr[3] = iArr[3] + 1;
                    }
                    if (fT < 0.0f) {
                        iArr[2] = iArr[2] + 1;
                    }
                }
            }
            int i15 = iArr[0];
            int i16 = 0;
            for (int i17 = 4; i13 < i17; i17 = 4) {
                int i18 = iArr[i13];
                if (i15 < i18) {
                    i16 = i13;
                    i15 = i18;
                }
                i13++;
            }
            i14 = i16;
        } else {
            i10 = 3;
            i11 = 2;
        }
        int i19 = 0;
        while (i19 < viewArrA.length) {
            o oVar2 = map2.get(viewArrA[i19]);
            if (oVar2 != null) {
                float fT2 = oVar2.t() - oVar2.G();
                float fU2 = oVar2.u() - oVar2.H();
                if (i14 == 0) {
                    if (fU2 > 0.0f) {
                        if (this.f40207t) {
                        }
                    }
                    i12 = this.f40208u;
                    if (i12 != -1) {
                        oVar2.a(gVar4);
                        oVar2.a(gVar5);
                        oVar2.a(jVar);
                        oVar2.a(jVar2);
                        if (this.f40205r > 0) {
                            oVar2.a(gVar);
                            oVar2.a(gVar2);
                        }
                        if (this.f40206s > 0) {
                            oVar2.a(gVar6);
                            oVar2.a(gVar3);
                        }
                    } else {
                        motionLayout.B0(i12, oVar2);
                    }
                } else if (i14 == 1) {
                    if (fU2 < 0.0f) {
                        if (this.f40207t) {
                        }
                    }
                    i12 = this.f40208u;
                    if (i12 != -1) {
                    }
                } else if (i14 == i11) {
                    if (fT2 < 0.0f) {
                        if (this.f40207t) {
                        }
                    }
                    i12 = this.f40208u;
                    if (i12 != -1) {
                    }
                } else if (i14 != i10 || fT2 <= 0.0f || (this.f40207t && fU2 != 0.0f)) {
                    i12 = this.f40208u;
                    if (i12 != -1) {
                    }
                }
            }
            i19++;
            map2 = map;
            i10 = 3;
            i11 = 2;
        }
    }

    public MotionEffect(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40202o = 0.1f;
        this.f40203p = 49;
        this.f40204q = 50;
        this.f40205r = 0;
        this.f40206s = 0;
        this.f40207t = true;
        this.f40208u = -1;
        this.f40209v = -1;
        S(context, attributeSet);
    }

    public MotionEffect(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40202o = 0.1f;
        this.f40203p = 49;
        this.f40204q = 50;
        this.f40205r = 0;
        this.f40206s = 0;
        this.f40207t = true;
        this.f40208u = -1;
        this.f40209v = -1;
        S(context, attributeSet);
    }
}