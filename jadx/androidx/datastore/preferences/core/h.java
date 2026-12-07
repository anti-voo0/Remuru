package androidx.datastore.preferences.core;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.j;
import androidx.datastore.preferences.core.d;
import androidx.datastore.preferences.e;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: PreferencesSerializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006!"}, d2 = {"Landroidx/datastore/preferences/core/h;", "Landroidx/datastore/core/j;", "Landroidx/datastore/preferences/core/d;", "<init>", "()V", "", "value", "Landroidx/datastore/preferences/e$f;", "d", "(Ljava/lang/Object;)Landroidx/datastore/preferences/e$f;", "", "name", "Landroidx/datastore/preferences/core/a;", "mutablePreferences", "", "a", "(Ljava/lang/String;Landroidx/datastore/preferences/e$f;Landroidx/datastore/preferences/core/a;)V", "Ljava/io/InputStream;", "input", "Q", "(Ljava/io/InputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", "e", "(Landroidx/datastore/preferences/core/d;Ljava/io/OutputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "fileExtension", "()Landroidx/datastore/preferences/core/d;", "defaultValue", "datastore-preferences-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class h implements j<d> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final String f44743b = "preferences_pb";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final h f44742a = new h();

    /* JADX INFO: compiled from: PreferencesSerializer.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44744a;

        static {
            int[] iArr = new int[e.f.b.values().length];
            iArr[e.f.b.BOOLEAN.ordinal()] = 1;
            iArr[e.f.b.FLOAT.ordinal()] = 2;
            iArr[e.f.b.DOUBLE.ordinal()] = 3;
            iArr[e.f.b.INTEGER.ordinal()] = 4;
            iArr[e.f.b.LONG.ordinal()] = 5;
            iArr[e.f.b.STRING.ordinal()] = 6;
            iArr[e.f.b.STRING_SET.ordinal()] = 7;
            iArr[e.f.b.VALUE_NOT_SET.ordinal()] = 8;
            f44744a = iArr;
        }
    }

    private h() {
    }

    private final void a(String str, e.f fVar, androidx.datastore.preferences.core.a aVar) throws CorruptionException {
        e.f.b bVarC = fVar.C();
        switch (bVarC == null ? -1 : a.f44744a[bVarC.ordinal()]) {
            case -1:
                throw new CorruptionException("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                d.a<Boolean> aVarA = f.a(str);
                Boolean boolValueOf = Boolean.valueOf(fVar.R());
                aVar.getClass();
                aVar.p(aVarA, boolValueOf);
                return;
            case 2:
                d.a<Float> aVarC = f.c(str);
                Float fValueOf = Float.valueOf(fVar.E());
                aVar.getClass();
                aVar.p(aVarC, fValueOf);
                return;
            case 3:
                d.a<Double> aVarB = f.b(str);
                Double dValueOf = Double.valueOf(fVar.H());
                aVar.getClass();
                aVar.p(aVarB, dValueOf);
                return;
            case 4:
                d.a<Integer> aVarD = f.d(str);
                Integer numValueOf = Integer.valueOf(fVar.k());
                aVar.getClass();
                aVar.p(aVarD, numValueOf);
                return;
            case 5:
                d.a<Long> aVarE = f.e(str);
                Long lValueOf = Long.valueOf(fVar.n());
                aVar.getClass();
                aVar.p(aVarE, lValueOf);
                return;
            case 6:
                d.a<String> aVarF = f.f(str);
                String strL = fVar.L();
                Intrinsics.o(strL, "value.string");
                aVar.getClass();
                aVar.p(aVarF, strL);
                return;
            case 7:
                d.a<Set<String>> aVarG = f.g(str);
                List<String> listT = fVar.l().t();
                Intrinsics.o(listT, "value.stringSet.stringsList");
                Set setF6 = CollectionsKt.f6(listT);
                aVar.getClass();
                aVar.p(aVarG, setF6);
                return;
            case 8:
                throw new CorruptionException("Value not set.", null, 2, null);
        }
    }

    private final e.f d(Object obj) {
        if (obj instanceof Boolean) {
            e.f.a aVarE3 = e.f.e3();
            aVarE3.O1(((Boolean) obj).booleanValue());
            return aVarE3.build();
        }
        if (obj instanceof Float) {
            e.f.a aVarE32 = e.f.e3();
            aVarE32.U1(((Number) obj).floatValue());
            return aVarE32.build();
        }
        if (obj instanceof Double) {
            e.f.a aVarE33 = e.f.e3();
            aVarE33.T1(((Number) obj).doubleValue());
            return aVarE33.build();
        }
        if (obj instanceof Integer) {
            e.f.a aVarE34 = e.f.e3();
            aVarE34.V1(((Number) obj).intValue());
            return aVarE34.build();
        }
        if (obj instanceof Long) {
            e.f.a aVarE35 = e.f.e3();
            aVarE35.a2(((Number) obj).longValue());
            return aVarE35.build();
        }
        if (obj instanceof String) {
            e.f.a aVarE36 = e.f.e3();
            aVarE36.d2((String) obj);
            return aVarE36.build();
        }
        if (!(obj instanceof Set)) {
            throw new IllegalStateException(Intrinsics.C("PreferencesSerializer does not support type: ", obj.getClass().getName()));
        }
        e.f.a aVarE37 = e.f.e3();
        e.d.a aVarN2 = e.d.N2();
        aVarN2.l1((Set) obj);
        aVarE37.f2(aVarN2);
        return aVarE37.build();
    }

    @Override // androidx.datastore.core.j
    public d O() {
        return e.b();
    }

    @Override // androidx.datastore.core.j
    @m
    public Object Q(@l InputStream inputStream, @l Continuation<? super d> continuation) throws IOException {
        e.b bVarA = androidx.datastore.preferences.d.f44745a.a(inputStream);
        androidx.datastore.preferences.core.a aVarC = e.c(new d.b[0]);
        Map<String, e.f> mapW = bVarA.W();
        Intrinsics.o(mapW, "preferencesProto.preferencesMap");
        for (Map.Entry<String, e.f> entry : mapW.entrySet()) {
            String name = entry.getKey();
            e.f value = entry.getValue();
            h hVar = f44742a;
            Intrinsics.o(name, "name");
            Intrinsics.o(value, "value");
            hVar.a(name, value, aVarC);
        }
        return aVarC.e();
    }

    @l
    public d b() {
        return e.b();
    }

    @l
    public final String c() {
        return f44743b;
    }

    @Override // androidx.datastore.core.j
    @m
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Object P(@l d dVar, @l OutputStream outputStream, @l Continuation<? super Unit> continuation) throws IOException {
        Map<d.a<?>, Object> mapA = dVar.a();
        e.b.a aVarH2 = e.b.H2();
        for (Map.Entry<d.a<?>, Object> entry : mapA.entrySet()) {
            aVarH2.o1(entry.getKey().a(), d(entry.getValue()));
        }
        aVarH2.build().writeTo(outputStream);
        return Unit.f107790a;
    }
}