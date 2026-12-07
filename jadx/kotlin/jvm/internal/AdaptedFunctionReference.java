package kotlin.jvm.internal;

import androidx.compose.foundation.text.modifiers.k0;
import java.io.Serializable;
import kotlin.SinceKotlin;
import kotlin.reflect.KDeclarationContainer;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.4")
public class AdaptedFunctionReference implements FunctionBase, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f108257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f108258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f108259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f108260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f108261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f108262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f108263g;

    public AdaptedFunctionReference(int i10, Class cls, String str, String str2, int i11) {
        this(i10, CallableReference.NO_RECEIVER, cls, str, str2, i11);
    }

    public KDeclarationContainer d() {
        Class cls = this.f108258b;
        if (cls == null) {
            return null;
        }
        return this.f108261e ? Reflection.g(cls) : Reflection.d(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdaptedFunctionReference)) {
            return false;
        }
        AdaptedFunctionReference adaptedFunctionReference = (AdaptedFunctionReference) obj;
        return this.f108261e == adaptedFunctionReference.f108261e && this.f108262f == adaptedFunctionReference.f108262f && this.f108263g == adaptedFunctionReference.f108263g && Intrinsics.g(this.f108257a, adaptedFunctionReference.f108257a) && Intrinsics.g(this.f108258b, adaptedFunctionReference.f108258b) && this.f108259c.equals(adaptedFunctionReference.f108259c) && this.f108260d.equals(adaptedFunctionReference.f108260d);
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.f108262f;
    }

    public int hashCode() {
        Object obj = this.f108257a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f108258b;
        return ((((k0.a(this.f108260d, k0.a(this.f108259c, (iHashCode + (cls != null ? cls.hashCode() : 0)) * 31, 31), 31) + (this.f108261e ? 1231 : 1237)) * 31) + this.f108262f) * 31) + this.f108263g;
    }

    public String toString() {
        return Reflection.w(this);
    }

    public AdaptedFunctionReference(int i10, Object obj, Class cls, String str, String str2, int i11) {
        this.f108257a = obj;
        this.f108258b = cls;
        this.f108259c = str;
        this.f108260d = str2;
        this.f108261e = (i11 & 1) == 1;
        this.f108262f = i10;
        this.f108263g = i11 >> 1;
    }
}