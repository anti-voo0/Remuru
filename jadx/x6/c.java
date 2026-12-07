package x6;

import android.content.Context;
import com.google.firebase.components.g;
import com.google.firebase.p;
import java.lang.annotation.Annotation;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Firebase.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\b\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\"\n\b\u0000\u0010\u0011\u0018\u0001*\u00020\u0010H\u0082\b¢\u0006\u0004\b\u0014\u0010\u0015\"\u0015\u0010\u0018\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u000b\u001a\u00020\n*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lx6/b;", "", "name", "Lcom/google/firebase/g;", "a", "(Lx6/b;Ljava/lang/String;)Lcom/google/firebase/g;", "Landroid/content/Context;", "context", "e", "(Lx6/b;Landroid/content/Context;)Lcom/google/firebase/g;", "Lcom/google/firebase/p;", "options", "f", "(Lx6/b;Landroid/content/Context;Lcom/google/firebase/p;)Lcom/google/firebase/g;", "g", "(Lx6/b;Landroid/content/Context;Lcom/google/firebase/p;Ljava/lang/String;)Lcom/google/firebase/g;", "", "T", "Lcom/google/firebase/components/c;", "Lkotlinx/coroutines/m0;", "b", "()Lcom/google/firebase/components/c;", "c", "(Lx6/b;)Lcom/google/firebase/g;", "app", "d", "(Lx6/b;)Lcom/google/firebase/p;", "com.google.firebase-firebase-common"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: compiled from: Firebase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lcom/google/firebase/components/d;", "kotlin.jvm.PlatformType", "c", "Lkotlinx/coroutines/m0;", "b", "(Lcom/google/firebase/components/d;)Lkotlinx/coroutines/m0;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseKt$coroutineDispatcher$1\n*L\n1#1,158:1\n*E\n"})
    public static final class a<T> implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a<T> f119665a = new a<>();

        @Override // com.google.firebase.components.g
        public Object a(com.google.firebase.components.d dVar) {
            Intrinsics.P();
            throw null;
        }

        public final m0 b(com.google.firebase.components.d dVar) {
            Intrinsics.P();
            throw null;
        }
    }

    @l
    public static final com.google.firebase.g a(@l b bVar, @l String name) {
        Intrinsics.p(bVar, "<this>");
        Intrinsics.p(name, "name");
        return com.google.firebase.g.q(name);
    }

    private static final <T extends Annotation> com.google.firebase.components.c<m0> b() {
        Intrinsics.P();
        throw null;
    }

    @l
    public static final com.google.firebase.g c(@l b bVar) {
        Intrinsics.p(bVar, "<this>");
        return com.google.firebase.g.p();
    }

    @l
    public static final p d(@l b bVar) {
        Intrinsics.p(bVar, "<this>");
        p pVarS = c(b.f119664a).s();
        Intrinsics.o(pVarS, "Firebase.app.options");
        return pVarS;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @m
    public static final com.google.firebase.g e(@l b bVar, @l Context context) {
        Intrinsics.p(bVar, "<this>");
        Intrinsics.p(context, "context");
        return com.google.firebase.g.x(context);
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @l
    public static final com.google.firebase.g f(@l b bVar, @l Context context, @l p options) {
        Intrinsics.p(bVar, "<this>");
        Intrinsics.p(context, "context");
        Intrinsics.p(options, "options");
        return com.google.firebase.g.y(context, options);
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @l
    public static final com.google.firebase.g g(@l b bVar, @l Context context, @l p options, @l String name) {
        Intrinsics.p(bVar, "<this>");
        Intrinsics.p(context, "context");
        Intrinsics.p(options, "options");
        Intrinsics.p(name, "name");
        return com.google.firebase.g.z(context, options, name);
    }
}