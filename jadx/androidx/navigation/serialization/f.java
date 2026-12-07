package androidx.navigation.serialization;

import androidx.navigation.g3;
import androidx.navigation.serialization.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.descriptors.n;

/* JADX INFO: compiled from: NavTypeConverter.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0017\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlinx/serialization/descriptors/f;", "Landroidx/navigation/g3;", "b", "(Lkotlinx/serialization/descriptors/f;)Landroidx/navigation/g3;", "d", "c", "Ljava/lang/Class;", "a", "(Lkotlinx/serialization/descriptors/f;)Ljava/lang/Class;", "navigation-common_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {
    private static final Class<?> a(kotlinx.serialization.descriptors.f fVar) {
        String strZ2 = StringsKt.z2(fVar.h(), "?", "", false, 4, null);
        try {
            return Class.forName(strZ2);
        } catch (ClassNotFoundException unused) {
            if (StringsKt.n3(strZ2, ".", false, 2, null)) {
                return Class.forName(new Regex("(\\.+)(?!.*\\.)").p(strZ2, "\\$"));
            }
            String strA = "Cannot find class with name \"" + fVar.h() + "\". Ensure that the serialName for this argument is the default fully qualified name";
            if (fVar.U() instanceof n.b) {
                strA = androidx.camera.core.k.a(strA, ".\nIf the build is minified, try annotating the Enum class with \"androidx.annotation.Keep\" to ensure the Enum is not removed.");
            }
            throw new IllegalArgumentException(strA);
        }
    }

    @qd.l
    public static final g3<?> b(@qd.l kotlinx.serialization.descriptors.f fVar) {
        Intrinsics.p(fVar, "<this>");
        g3<?> g3VarD = g3.f59069c.d(a(fVar), false);
        return g3VarD == null ? s.f59354t : g3VarD;
    }

    @qd.l
    public static final g3<?> c(@qd.l kotlinx.serialization.descriptors.f fVar) {
        Intrinsics.p(fVar, "<this>");
        return new b.a(a(fVar.d(0)));
    }

    @qd.l
    public static final g3<?> d(@qd.l kotlinx.serialization.descriptors.f fVar) {
        Intrinsics.p(fVar, "<this>");
        Class<?> clsA = a(fVar);
        return Enum.class.isAssignableFrom(clsA) ? new b.C0488b(clsA) : s.f59354t;
    }
}