package androidx.work.impl;

import android.content.Context;
import androidx.annotation.c1;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WorkDatabasePathHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, d2 = {"Landroidx/work/impl/k0;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "d", "(Landroid/content/Context;)V", "Ljava/io/File;", "c", "(Landroid/content/Context;)Ljava/io/File;", "", "e", "(Landroid/content/Context;)Ljava/util/Map;", "b", "a", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWorkDatabasePathHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkDatabasePathHelper.kt\nandroidx/work/impl/WorkDatabasePathHelper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,122:1\n215#2,2:123\n8676#3,2:125\n9358#3,4:127\n*S KotlinDebug\n*F\n+ 1 WorkDatabasePathHelper.kt\nandroidx/work/impl/WorkDatabasePathHelper\n*L\n46#1:123,2\n75#1:125,2\n75#1:127,4\n*E\n"})
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final k0 f65403a = new k0();

    private k0() {
    }

    @androidx.annotation.x0(23)
    private final File c(Context context) {
        return new File(a.f65054a.a(context), "androidx.work.workdb");
    }

    @JvmStatic
    public static final void d(@qd.l Context context) {
        Intrinsics.p(context, "context");
        k0 k0Var = f65403a;
        if (k0Var.b(context).exists()) {
            androidx.work.d0 d0VarE = androidx.work.d0.e();
            String unused = l0.f65449a;
            d0VarE.getClass();
            for (Map.Entry<File, File> entry : k0Var.e(context).entrySet()) {
                File key = entry.getKey();
                File value = entry.getValue();
                if (key.exists()) {
                    if (value.exists()) {
                        androidx.work.d0 d0VarE2 = androidx.work.d0.e();
                        String unused2 = l0.f65449a;
                        value.toString();
                        d0VarE2.getClass();
                    }
                    if (key.renameTo(value)) {
                        key.toString();
                        value.toString();
                    } else {
                        key.toString();
                        value.toString();
                    }
                    androidx.work.d0 d0VarE3 = androidx.work.d0.e();
                    String unused3 = l0.f65449a;
                    d0VarE3.getClass();
                }
            }
        }
    }

    @qd.l
    public final File a(@qd.l Context context) {
        Intrinsics.p(context, "context");
        return c(context);
    }

    @qd.l
    public final File b(@qd.l Context context) {
        Intrinsics.p(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        Intrinsics.o(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        return databasePath;
    }

    @qd.l
    public final Map<File, File> e(@qd.l Context context) {
        Intrinsics.p(context, "context");
        File fileB = b(context);
        File fileC = c(context);
        String[] strArr = l0.f65451c;
        int iJ = MapsKt.j(strArr.length);
        if (iJ < 16) {
            iJ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ);
        for (String str : strArr) {
            Pair pair = new Pair(new File(fileB.getPath() + str), new File(fileC.getPath() + str));
            linkedHashMap.put(pair.e(), pair.f());
        }
        return MapsKt.o0(linkedHashMap, new Pair(fileB, fileC));
    }
}