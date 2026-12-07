package androidx.constraintlayout.core.state.helpers;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.constraintlayout.core.state.k;
import java.util.HashMap;

/* JADX INFO: compiled from: ChainReference.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends androidx.constraintlayout.core.state.f {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    protected float f39656q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    @o0
    @Deprecated
    protected HashMap<String, Float> f39657r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    @o0
    @Deprecated
    protected HashMap<String, Float> f39658s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    @o0
    @Deprecated
    protected HashMap<String, Float> f39659t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private HashMap<String, Float> f39660u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private HashMap<String, Float> f39661v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    @o0
    protected k.a f39662w0;

    public d(@o0 k kVar, @o0 k.d dVar) {
        super(kVar, dVar);
        this.f39656q0 = 0.5f;
        this.f39657r0 = new HashMap<>();
        this.f39658s0 = new HashMap<>();
        this.f39659t0 = new HashMap<>();
        this.f39662w0 = k.a.SPREAD;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void U0(@o0 Object obj, float f10, float f11, float f12, float f13, float f14) {
        super.P0(obj);
        String string = obj.toString();
        if (!Float.isNaN(f10)) {
            this.f39657r0.put(string, Float.valueOf(f10));
        }
        if (!Float.isNaN(f11)) {
            this.f39658s0.put(string, Float.valueOf(f11));
        }
        if (!Float.isNaN(f12)) {
            this.f39659t0.put(string, Float.valueOf(f12));
        }
        if (!Float.isNaN(f13)) {
            if (this.f39660u0 == null) {
                this.f39660u0 = new HashMap<>();
            }
            this.f39660u0.put(string, Float.valueOf(f13));
        }
        if (Float.isNaN(f14)) {
            return;
        }
        if (this.f39661v0 == null) {
            this.f39661v0 = new HashMap<>();
        }
        this.f39661v0.put(string, Float.valueOf(f14));
    }

    public void V0(@o0 String str, float f10, float f11, float f12) {
        U0(str, f10, f11, f12, 0.0f, 0.0f);
    }

    @Override // androidx.constraintlayout.core.state.a
    @o0
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public d n(float f10) {
        this.f39656q0 = f10;
        return this;
    }

    public float X0() {
        return this.f39656q0;
    }

    float Y0(@o0 String str) {
        HashMap<String, Float> map = this.f39661v0;
        if (map == null || !map.containsKey(str)) {
            return 0.0f;
        }
        return this.f39661v0.get(str).floatValue();
    }

    protected float Z0(@o0 String str) {
        if (this.f39659t0.containsKey(str)) {
            return this.f39659t0.get(str).floatValue();
        }
        return 0.0f;
    }

    float a1(@o0 String str) {
        HashMap<String, Float> map = this.f39660u0;
        if (map == null || !map.containsKey(str)) {
            return 0.0f;
        }
        return this.f39660u0.get(str).floatValue();
    }

    protected float b1(@o0 String str) {
        if (this.f39658s0.containsKey(str)) {
            return this.f39658s0.get(str).floatValue();
        }
        return 0.0f;
    }

    @o0
    public k.a c1() {
        return k.a.SPREAD;
    }

    protected float d1(@o0 String str) {
        if (this.f39657r0.containsKey(str)) {
            return this.f39657r0.get(str).floatValue();
        }
        return -1.0f;
    }

    @o0
    public d e1(@o0 k.a aVar) {
        this.f39662w0 = aVar;
        return this;
    }
}