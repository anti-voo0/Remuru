package androidx.navigation.serialization;

import androidx.navigation.g3;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RouteBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u000bB\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001f\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00072\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00072\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00132\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0016\u0010!\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0016\u0010\"\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010 ¨\u0006#"}, d2 = {"Landroidx/navigation/serialization/g;", "T", "", "Lkotlinx/serialization/j;", "serializer", "<init>", "(Lkotlinx/serialization/j;)V", "", "path", "(Ljava/lang/String;Lkotlinx/serialization/j;)V", "", "a", "(Ljava/lang/String;)V", "name", "value", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "", "index", "Landroidx/navigation/g3;", "type", "Landroidx/navigation/serialization/g$a;", "f", "(ILandroidx/navigation/g3;)Landroidx/navigation/serialization/g$a;", "e", "()Ljava/lang/String;", "d", "(ILjava/lang/String;Landroidx/navigation/g3;)V", "", "c", "(ILjava/lang/String;Landroidx/navigation/g3;Ljava/util/List;)V", "Lkotlinx/serialization/j;", "Ljava/lang/String;", "pathArgs", "queryArgs", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRouteBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RouteBuilder.kt\nandroidx/navigation/serialization/RouteBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n1863#2,2:112\n*S KotlinDebug\n*F\n+ 1 RouteBuilder.kt\nandroidx/navigation/serialization/RouteBuilder\n*L\n88#1:112,2\n*E\n"})
public final class g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.j<T> f59327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f59328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private String f59329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private String f59330d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: RouteBuilder.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/navigation/serialization/g$a;", "", "<init>", "(Ljava/lang/String;I)V", "PATH", "QUERY", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a PATH = new a("PATH", 0);
        public static final a QUERY = new a("QUERY", 1);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{PATH, QUERY};
        }

        @qd.l
        public static EnumEntries<a> b() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: RouteBuilder.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59331a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.QUERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f59331a = iArr;
        }
    }

    public g(@qd.l kotlinx.serialization.j<T> serializer) {
        Intrinsics.p(serializer, "serializer");
        this.f59329c = "";
        this.f59330d = "";
        this.f59327a = serializer;
        this.f59328b = serializer.a().h();
    }

    private final void a(String str) {
        this.f59329c += '/' + str;
    }

    private final void b(String str, String str2) {
        this.f59330d += (this.f59330d.length() == 0 ? "?" : "&") + str + org.objectweb.asm.signature.b.f117579d + str2;
    }

    private final a f(int i10, g3<Object> g3Var) {
        return ((g3Var instanceof androidx.navigation.r) || this.f59327a.a().i(i10)) ? a.QUERY : a.PATH;
    }

    public final void c(int i10, @qd.l String name, @qd.l g3<Object> type, @qd.l List<String> value) {
        Intrinsics.p(name, "name");
        Intrinsics.p(type, "type");
        Intrinsics.p(value, "value");
        int i11 = b.f59331a[f(i10, type).ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                b(name, (String) it.next());
            }
            return;
        }
        if (value.size() == 1) {
            a((String) CollectionsKt.G2(value));
            return;
        }
        StringBuilder sbA = androidx.appcompat.view.g.a("Expected one value for argument ", name, ", found ");
        sbA.append(value.size());
        sbA.append("values instead.");
        throw new IllegalArgumentException(sbA.toString().toString());
    }

    public final void d(int i10, @qd.l String name, @qd.l g3<Object> type) {
        Intrinsics.p(name, "name");
        Intrinsics.p(type, "type");
        int i11 = b.f59331a[f(i10, type).ordinal()];
        if (i11 == 1) {
            a(a0.c.a("{", name, '}'));
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            b(name, a0.c.a("{", name, '}'));
        }
    }

    @qd.l
    public final String e() {
        return this.f59328b + this.f59329c + this.f59330d;
    }

    public g(@qd.l String path, @qd.l kotlinx.serialization.j<T> serializer) {
        Intrinsics.p(path, "path");
        Intrinsics.p(serializer, "serializer");
        this.f59329c = "";
        this.f59330d = "";
        this.f59327a = serializer;
        this.f59328b = path;
    }
}