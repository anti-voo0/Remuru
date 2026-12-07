package okio;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: ForwardingFileSystem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J%\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001a2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0018H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0018H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0018H\u0016¢\u0006\u0004\b+\u0010*J\u001f\u0010-\u001a\u00020,2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0018H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020,2\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020,2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0018H\u0016¢\u0006\u0004\b3\u0010.J\u001f\u00104\u001a\u00020,2\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u00102J\u000f\u00105\u001a\u00020\u0007H\u0016¢\u0006\u0004\b5\u00106R\u0017\u0010\u0002\u001a\u00020\u00018\u0007¢\u0006\f\n\u0004\b+\u00107\u001a\u0004\b8\u00109¨\u0006:"}, d2 = {"Lokio/w;", "Lokio/v;", "delegate", "<init>", "(Lokio/v;)V", "Lokio/s0;", "path", "", "functionName", "parameterName", "O", "(Lokio/s0;Ljava/lang/String;Ljava/lang/String;)Lokio/s0;", "P", "(Lokio/s0;Ljava/lang/String;)Lokio/s0;", "h", "(Lokio/s0;)Lokio/s0;", "Lokio/u;", "E", "(Lokio/s0;)Lokio/u;", "dir", "", "y", "(Lokio/s0;)Ljava/util/List;", "z", "", "followSymlinks", "Lkotlin/sequences/Sequence;", "B", "(Lokio/s0;Z)Lkotlin/sequences/Sequence;", "file", "Lokio/t;", "F", "(Lokio/s0;)Lokio/t;", "mustCreate", "mustExist", "H", "(Lokio/s0;ZZ)Lokio/t;", "Lokio/c1;", "M", "(Lokio/s0;)Lokio/c1;", "Lokio/a1;", "K", "(Lokio/s0;Z)Lokio/a1;", "e", "", "n", "(Lokio/s0;Z)V", "source", "target", "g", "(Lokio/s0;Lokio/s0;)V", "r", "p", "toString", "()Ljava/lang/String;", "Lokio/v;", "N", "()Lokio/v;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nForwardingFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForwardingFileSystem.kt\nokio/ForwardingFileSystem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,243:1\n1620#2,3:244\n1620#2,3:247\n*S KotlinDebug\n*F\n+ 1 ForwardingFileSystem.kt\nokio/ForwardingFileSystem\n*L\n166#1:244,3\n174#1:247,3\n*E\n"})
public abstract class w extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final v f115977e;

    /* JADX INFO: compiled from: ForwardingFileSystem.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lokio/s0;", "it", "d", "(Lokio/s0;)Lokio/s0;"}, k = 3, mv = {1, 9, 0})
    static final class a extends Lambda implements Function1<s0, s0> {
        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final s0 invoke(@qd.l s0 it) {
            Intrinsics.p(it, "it");
            return w.this.P(it, "listRecursively");
        }
    }

    public w(@qd.l v delegate) {
        Intrinsics.p(delegate, "delegate");
        this.f115977e = delegate;
    }

    @Override // okio.v
    @qd.l
    public Sequence<s0> B(@qd.l s0 dir, boolean z10) {
        Intrinsics.p(dir, "dir");
        return SequencesKt.N1(this.f115977e.B(O(dir, "listRecursively", "dir"), z10), new a());
    }

    @Override // okio.v
    @qd.m
    public u E(@qd.l s0 path) throws IOException {
        Intrinsics.p(path, "path");
        u uVarE = this.f115977e.E(O(path, "metadataOrNull", "path"));
        if (uVarE == null) {
            return null;
        }
        return uVarE.i() == null ? uVarE : u.b(uVarE, false, false, P(uVarE.i(), "metadataOrNull"), null, null, null, null, null, 251, null);
    }

    @Override // okio.v
    @qd.l
    public t F(@qd.l s0 file) throws IOException {
        Intrinsics.p(file, "file");
        return this.f115977e.F(O(file, "openReadOnly", "file"));
    }

    @Override // okio.v
    @qd.l
    public t H(@qd.l s0 file, boolean z10, boolean z11) throws IOException {
        Intrinsics.p(file, "file");
        return this.f115977e.H(O(file, "openReadWrite", "file"), z10, z11);
    }

    @Override // okio.v
    @qd.l
    public a1 K(@qd.l s0 file, boolean z10) throws IOException {
        Intrinsics.p(file, "file");
        return this.f115977e.K(O(file, "sink", "file"), z10);
    }

    @Override // okio.v
    @qd.l
    public c1 M(@qd.l s0 file) throws IOException {
        Intrinsics.p(file, "file");
        return this.f115977e.M(O(file, "source", "file"));
    }

    @qd.l
    @JvmName(name = "delegate")
    public final v N() {
        return this.f115977e;
    }

    @qd.l
    public s0 O(@qd.l s0 path, @qd.l String functionName, @qd.l String parameterName) {
        Intrinsics.p(path, "path");
        Intrinsics.p(functionName, "functionName");
        Intrinsics.p(parameterName, "parameterName");
        return path;
    }

    @qd.l
    public s0 P(@qd.l s0 path, @qd.l String functionName) {
        Intrinsics.p(path, "path");
        Intrinsics.p(functionName, "functionName");
        return path;
    }

    @Override // okio.v
    @qd.l
    public a1 e(@qd.l s0 file, boolean z10) throws IOException {
        Intrinsics.p(file, "file");
        return this.f115977e.e(O(file, "appendingSink", "file"), z10);
    }

    @Override // okio.v
    public void g(@qd.l s0 source, @qd.l s0 target) throws IOException {
        Intrinsics.p(source, "source");
        Intrinsics.p(target, "target");
        this.f115977e.g(O(source, "atomicMove", "source"), O(target, "atomicMove", "target"));
    }

    @Override // okio.v
    @qd.l
    public s0 h(@qd.l s0 path) throws IOException {
        Intrinsics.p(path, "path");
        return P(this.f115977e.h(O(path, "canonicalize", "path")), "canonicalize");
    }

    @Override // okio.v
    public void n(@qd.l s0 dir, boolean z10) throws IOException {
        Intrinsics.p(dir, "dir");
        this.f115977e.n(O(dir, "createDirectory", "dir"), z10);
    }

    @Override // okio.v
    public void p(@qd.l s0 source, @qd.l s0 target) throws IOException {
        Intrinsics.p(source, "source");
        Intrinsics.p(target, "target");
        this.f115977e.p(O(source, "createSymlink", "source"), O(target, "createSymlink", "target"));
    }

    @Override // okio.v
    public void r(@qd.l s0 path, boolean z10) throws IOException {
        Intrinsics.p(path, "path");
        this.f115977e.r(O(path, "delete", "path"), z10);
    }

    @qd.l
    public String toString() {
        return ((ClassReference) Reflection.d(getClass())).V() + '(' + this.f115977e + ')';
    }

    @Override // okio.v
    @qd.l
    public List<s0> y(@qd.l s0 dir) throws IOException {
        Intrinsics.p(dir, "dir");
        List listY = this.f115977e.y(O(dir, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listY.iterator();
        while (it.hasNext()) {
            arrayList.add(P((s0) it.next(), "list"));
        }
        CollectionsKt.o0(arrayList);
        return arrayList;
    }

    @Override // okio.v
    @qd.m
    public List<s0> z(@qd.l s0 dir) {
        Intrinsics.p(dir, "dir");
        List listZ = this.f115977e.z(O(dir, "listOrNull", "dir"));
        if (listZ == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listZ.iterator();
        while (it.hasNext()) {
            arrayList.add(P((s0) it.next(), "listOrNull"));
        }
        CollectionsKt.o0(arrayList);
        return arrayList;
    }
}