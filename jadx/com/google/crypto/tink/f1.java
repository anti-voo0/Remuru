package com.google.crypto.tink;

import androidx.camera.camera2.internal.o3;
import androidx.camera.camera2.internal.y4;
import com.google.crypto.tink.internal.k0;
import com.google.crypto.tink.internal.n0;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.l5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.q5;
import com.google.crypto.tink.proto.r5;
import com.google.crypto.tink.proto.v2;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: KeysetHandle.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f1 implements com.google.crypto.tink.internal.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q5 f85627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f85628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.crypto.tink.internal.u f85629c;

    /* JADX INFO: compiled from: KeysetHandle.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85630a;

        static {
            int[] iArr = new int[l5.values().length];
            f85630a = iArr;
            try {
                iArr[l5.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85630a[l5.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85630a[l5.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: KeysetHandle.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<a> f85631a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private GeneralSecurityException f85632b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.crypto.tink.internal.u f85633c = com.google.crypto.tink.internal.u.f86039b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f85634d = false;

        /* JADX INFO: compiled from: KeysetHandle.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f85635a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private a1 f85636b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @tb.h
            private final x0 f85637c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @tb.h
            private final o1 f85638d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private C0907b f85639e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @tb.h
            private b f85640f;

            /* synthetic */ a(x0 x0Var, a aVar) {
                this(x0Var);
            }

            public a1 i() {
                return this.f85636b;
            }

            public boolean j() {
                return this.f85635a;
            }

            @y5.a
            public a k() {
                b bVar = this.f85640f;
                if (bVar != null) {
                    bVar.f();
                }
                this.f85635a = true;
                return this;
            }

            @y5.a
            public a l(a1 status) {
                this.f85636b = status;
                return this;
            }

            @y5.a
            public a m(int id2) {
                this.f85639e = C0907b.a(id2);
                return this;
            }

            @y5.a
            public a n() {
                this.f85639e = C0907b.b();
                return this;
            }

            /* synthetic */ a(o1 o1Var, a aVar) {
                this(o1Var);
            }

            private a(x0 key) {
                this.f85636b = a1.f85207b;
                this.f85639e = null;
                this.f85640f = null;
                this.f85637c = key;
                this.f85638d = null;
            }

            private a(o1 parameters) {
                this.f85636b = a1.f85207b;
                this.f85639e = null;
                this.f85640f = null;
                this.f85637c = null;
                this.f85638d = parameters;
            }
        }

        static void b(b bVar, GeneralSecurityException generalSecurityException) {
            bVar.f85632b = generalSecurityException;
        }

        private static void e(List<a> entries) throws GeneralSecurityException {
            for (int i10 = 0; i10 < entries.size() - 1; i10++) {
                if (entries.get(i10).f85639e == C0907b.f85641b && entries.get(i10 + 1).f85639e != C0907b.f85641b) {
                    throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            Iterator<a> it = this.f85631a.iterator();
            while (it.hasNext()) {
                it.next().f85635a = false;
            }
        }

        private static int i(a builderEntry, Set<Integer> idsSoFar) throws GeneralSecurityException {
            if (builderEntry.f85639e != null) {
                return builderEntry.f85639e == C0907b.f85641b ? j(idsSoFar) : C0907b.d(builderEntry.f85639e);
            }
            throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
        }

        private static int j(Set<Integer> ids) {
            int iF = 0;
            while (true) {
                if (iF != 0 && !ids.contains(Integer.valueOf(iF))) {
                    return iF;
                }
                iF = com.google.crypto.tink.internal.w0.f();
            }
        }

        private void l(GeneralSecurityException errorToThrow) {
            this.f85632b = errorToThrow;
        }

        @y5.a
        public b c(a entry) {
            if (entry.f85640f != null) {
                throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
            }
            if (entry.f85635a) {
                f();
            }
            entry.f85640f = this;
            this.f85631a.add(entry);
            return this;
        }

        public f1 d() throws GeneralSecurityException {
            c cVar;
            q5.c cVarJ;
            if (this.f85632b != null) {
                throw new GeneralSecurityException("Cannot build keyset due to error in original", this.f85632b);
            }
            if (this.f85634d) {
                throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
            }
            this.f85634d = true;
            q5.b bVarHa = q5.ha();
            ArrayList arrayList = new ArrayList(this.f85631a.size());
            e(this.f85631a);
            HashSet hashSet = new HashSet();
            a aVar = null;
            Integer numValueOf = null;
            for (a aVar2 : this.f85631a) {
                if (aVar2.f85636b == null) {
                    throw new GeneralSecurityException("Key Status not set.");
                }
                int i10 = i(aVar2, hashSet);
                if (hashSet.contains(Integer.valueOf(i10))) {
                    throw new GeneralSecurityException(y4.a("Id ", i10, " is used twice in the keyset"));
                }
                hashSet.add(Integer.valueOf(i10));
                if (aVar2.f85637c != null) {
                    cVar = new c(aVar2.f85637c, aVar2.f85636b, i10, aVar2.f85635a, null);
                    cVarJ = f1.j(aVar2.f85637c, aVar2.f85636b, i10);
                } else {
                    x0 x0VarC = com.google.crypto.tink.internal.y.f().c(aVar2.f85638d, aVar2.f85638d.a() ? Integer.valueOf(i10) : null);
                    cVar = new c(x0VarC, aVar2.f85636b, i10, aVar2.f85635a, null);
                    cVarJ = f1.j(x0VarC, aVar2.f85636b, i10);
                }
                bVarHa.u9(cVarJ);
                if (aVar2.f85635a) {
                    if (numValueOf != null) {
                        throw new GeneralSecurityException("Two primaries were set");
                    }
                    numValueOf = Integer.valueOf(i10);
                    if (aVar2.f85636b != a1.f85207b) {
                        throw new GeneralSecurityException("Primary key is not enabled");
                    }
                }
                arrayList.add(cVar);
            }
            if (numValueOf == null) {
                throw new GeneralSecurityException("No primary was set");
            }
            bVarHa.A9(numValueOf.intValue());
            q5 q5VarBuild = bVarHa.build();
            f1.g(q5VarBuild);
            return new f1(q5VarBuild, arrayList, this.f85633c, aVar);
        }

        @y5.a
        public b g(int i10) {
            this.f85631a.remove(i10);
            return this;
        }

        public a h(int i10) {
            return this.f85631a.get(i10);
        }

        @Deprecated
        @y5.a
        public a k(int i10) {
            return this.f85631a.remove(i10);
        }

        @u5.a
        @y5.a
        public b m(com.google.crypto.tink.internal.u annotations) {
            this.f85633c = annotations;
            return this;
        }

        public int n() {
            return this.f85631a.size();
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.f1$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KeysetHandle.java */
        private static class C0907b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final C0907b f85641b = new C0907b();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f85642a;

            private C0907b() {
                this.f85642a = 0;
            }

            static C0907b a(int i10) {
                return new C0907b(i10);
            }

            static C0907b b() {
                return f85641b;
            }

            static int d(C0907b c0907b) {
                return c0907b.f85642a;
            }

            private static C0907b e(int id2) {
                return new C0907b(id2);
            }

            private int f() {
                return this.f85642a;
            }

            private static C0907b g() {
                return f85641b;
            }

            private C0907b(int id2) {
                this.f85642a = id2;
            }
        }
    }

    /* JADX INFO: compiled from: KeysetHandle.java */
    @y5.j
    public static final class c implements q.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x0 f85643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a1 f85644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f85645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f85646d;

        /* synthetic */ c(x0 x0Var, a1 a1Var, int i10, boolean z10, a aVar) {
            this(x0Var, a1Var, i10, z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d(c other) {
            return other.f85646d == this.f85646d && other.f85644b.equals(this.f85644b) && other.f85645c == this.f85645c && other.f85643a.a(this.f85643a);
        }

        @Override // com.google.crypto.tink.internal.q.a
        public boolean a() {
            return this.f85646d;
        }

        @Override // com.google.crypto.tink.internal.q.a
        public int getId() {
            return this.f85645c;
        }

        @Override // com.google.crypto.tink.internal.q.a
        public x0 getKey() {
            return this.f85643a;
        }

        @Override // com.google.crypto.tink.internal.q.a
        public a1 getStatus() {
            return this.f85644b;
        }

        private c(x0 key, a1 keyStatus, int id2, boolean isPrimary) {
            this.f85643a = key;
            this.f85644b = keyStatus;
            this.f85645c = id2;
            this.f85646d = isPrimary;
        }
    }

    /* synthetic */ f1(q5 q5Var, List list, com.google.crypto.tink.internal.u uVar, a aVar) {
        this(q5Var, list, uVar);
    }

    private <B, P> P D(final com.google.crypto.tink.internal.j jVar, Class<P> cls, final Class<B> cls2) throws GeneralSecurityException {
        b2.e(this.f85627a);
        n0.b bVarK = com.google.crypto.tink.internal.n0.k(cls2);
        bVarK.g(this.f85629c);
        for (int i10 = 0; i10 < this.f85628b.size(); i10++) {
            q5.c cVarG0 = this.f85627a.g0(i10);
            if (cVarG0.getStatus().equals(l5.ENABLED)) {
                c cVar = this.f85628b.get(i10);
                if (cVar == null) {
                    StringBuilder sbA = o3.a("Key parsing of key with index ", i10, " and type_url ");
                    sbA.append(cVarG0.w7().r());
                    sbA.append(" failed, unable to get primitive");
                    throw new GeneralSecurityException(sbA.toString());
                }
                x0 key = cVar.getKey();
                if (cVarG0.E1() == this.f85627a.h2()) {
                    bVarK.d(key, cVarG0);
                } else {
                    bVarK.b(key, cVarG0);
                }
            }
        }
        bVarK.e(new k0.b() { // from class: com.google.crypto.tink.e1
            @Override // com.google.crypto.tink.internal.k0.b
            public final Object a(x0 x0Var) {
                return jVar.c(x0Var, cls2);
            }
        });
        return (P) jVar.d(bVarK.f(), cls);
    }

    private static j5 E(j5 privateKeyData) throws GeneralSecurityException {
        if (privateKeyData.h6() == j5.c.ASYMMETRIC_PRIVATE) {
            return u1.k(privateKeyData.r(), privateKeyData.getValue());
        }
        throw new GeneralSecurityException("The keyset contains a non-private key");
    }

    public static b.a G(x0 key) {
        b.a aVar = new b.a(key, (a) null);
        Integer numB = key.b();
        if (numB != null) {
            aVar.m(numB.intValue());
        }
        return aVar;
    }

    public static b H() {
        return new b();
    }

    public static b I(f1 handle) {
        b bVar = new b();
        for (int i10 = 0; i10 < handle.f85628b.size(); i10++) {
            c cVar = handle.f85628b.get(i10);
            if (cVar == null) {
                b.b(bVar, new GeneralSecurityException(y4.a("Keyset-Entry in original keyset at position ", i10, " has wrong status or key parsing failed")));
                return bVar;
            }
            b.a aVarG = G(cVar.getKey());
            aVarG.m(cVar.getId());
            aVarG.l(cVar.getStatus());
            if (cVar.a()) {
                aVarG.k();
            }
            bVar.c(aVarG);
        }
        return bVar;
    }

    private static a1 J(l5 in) throws GeneralSecurityException {
        int i10 = a.f85630a[in.ordinal()];
        if (i10 == 1) {
            return a1.f85207b;
        }
        if (i10 == 2) {
            return a1.f85208c;
        }
        if (i10 == 3) {
            return a1.f85209d;
        }
        throw new GeneralSecurityException("Unknown key status");
    }

    @Deprecated
    public static final f1 L(h1 reader, com.google.crypto.tink.b masterKey) throws GeneralSecurityException, IOException {
        return O(reader, masterKey, new byte[0]);
    }

    @Deprecated
    public static final f1 M(h1 reader) throws GeneralSecurityException, IOException {
        try {
            return N(reader.read().o0());
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset");
        }
    }

    @Deprecated
    public static final f1 N(final byte[] serialized) throws GeneralSecurityException {
        try {
            q5 q5VarUa = q5.ua(serialized, com.google.crypto.tink.shaded.protobuf.u0.d());
            h(q5VarUa);
            return o(q5VarUa);
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset");
        }
    }

    @Deprecated
    public static final f1 O(h1 reader, com.google.crypto.tink.b masterKey, byte[] associatedData) throws GeneralSecurityException, IOException {
        v2 v2VarA = reader.a();
        f(v2VarA);
        return o(k(v2VarA, masterKey, associatedData));
    }

    private static l5 P(a1 in) {
        if (a1.f85207b.equals(in)) {
            return l5.ENABLED;
        }
        if (a1.f85208c.equals(in)) {
            return l5.DISABLED;
        }
        if (a1.f85209d.equals(in)) {
            return l5.DESTROYED;
        }
        throw new IllegalStateException("Unknown key status");
    }

    private static x0 Q(q5.c protoKey) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.c().i(S(protoKey), w1.a());
    }

    private static q5.c R(int id2, l5 status, com.google.crypto.tink.internal.q0 protoKeySerialization) {
        q5.c.a aVarHa = q5.c.ha();
        j5.b bVarCa = j5.ca();
        bVarCa.v9(protoKeySerialization.f());
        bVarCa.x9(protoKeySerialization.g());
        bVarCa.t9(protoKeySerialization.d());
        aVarHa.v9(bVarCa);
        aVarHa.A9(status);
        aVarHa.x9(id2);
        aVarHa.y9(protoKeySerialization.e());
        return aVarHa.build();
    }

    private static com.google.crypto.tink.internal.q0 S(q5.c protoKey) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.q0.b(protoKey.w7().r(), protoKey.w7().getValue(), protoKey.w7().h6(), protoKey.e0(), protoKey.e0() == e6.RAW ? null : Integer.valueOf(protoKey.E1()));
    }

    private static void f(v2 keyset) throws GeneralSecurityException {
        if (keyset == null || keyset.i4().size() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(q5 keyset) throws GeneralSecurityException {
        if (keyset == null || keyset.u4() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    private static void h(q5 keyset) throws GeneralSecurityException {
        for (q5.c cVar : keyset.b7()) {
            if (cVar.w7().h6() == j5.c.UNKNOWN_KEYMATERIAL || cVar.w7().h6() == j5.c.SYMMETRIC || cVar.w7().h6() == j5.c.ASYMMETRIC_PRIVATE) {
                throw new GeneralSecurityException(String.format("keyset contains key material of type %s for type url %s", cVar.w7().h6().name(), cVar.w7().r()));
            }
        }
    }

    @Deprecated
    public static final f1 i(com.google.crypto.tink.tinkkey.b keyHandle, com.google.crypto.tink.tinkkey.a access) throws GeneralSecurityException {
        g1 g1VarR = g1.r();
        g1VarR.c(keyHandle);
        g1VarR.q(b2.b(g1VarR.k().f85627a).h7(0).E1());
        return g1VarR.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q5.c j(x0 key, a1 keyStatus, int id2) throws GeneralSecurityException {
        com.google.crypto.tink.internal.q0 q0Var = (com.google.crypto.tink.internal.q0) com.google.crypto.tink.internal.f0.c().p(key, com.google.crypto.tink.internal.q0.class, w1.a());
        Integer numC = q0Var.c();
        if (numC == null || numC.intValue() == id2) {
            return R(id2, P(keyStatus), q0Var);
        }
        throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
    }

    private static q5 k(v2 encryptedKeyset, com.google.crypto.tink.b masterKey, byte[] associatedData) throws GeneralSecurityException {
        try {
            q5 q5VarUa = q5.ua(masterKey.b(encryptedKeyset.i4().v0(), associatedData), com.google.crypto.tink.shaded.protobuf.u0.d());
            g(q5VarUa);
            return q5VarUa;
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    private static v2 l(q5 keyset, com.google.crypto.tink.b masterKey, byte[] associatedData) throws GeneralSecurityException {
        byte[] bArrA = masterKey.a(keyset.o0(), associatedData);
        v2.b bVarZ9 = v2.Z9();
        bVarZ9.t9(com.google.crypto.tink.shaded.protobuf.u.w(bArrA));
        bVarZ9.v9(b2.b(keyset));
        return bVarZ9.build();
    }

    private c m(int i10) {
        if (this.f85628b.get(i10) != null) {
            return this.f85628b.get(i10);
        }
        throw new IllegalStateException(y4.a("Keyset-Entry at position ", i10, " has wrong status or key parsing failed"));
    }

    static final f1 o(q5 keyset) throws GeneralSecurityException {
        g(keyset);
        return new f1(keyset, w(keyset));
    }

    static final f1 p(q5 keyset, com.google.crypto.tink.internal.u annotations) throws GeneralSecurityException {
        g(keyset);
        return new f1(keyset, w(keyset), annotations);
    }

    public static b.a q(o1 parameters) {
        return new b.a(parameters, (a) null);
    }

    public static b.a r(String parametersName) throws GeneralSecurityException {
        return new b.a(com.google.crypto.tink.internal.b0.c().a(parametersName), (a) null);
    }

    public static final f1 s(b1 keyTemplate) throws GeneralSecurityException {
        return t(keyTemplate.i());
    }

    public static final f1 t(o1 parameters) throws GeneralSecurityException {
        b bVar = new b();
        b.a aVarQ = q(parameters);
        aVarQ.n();
        aVarQ.k();
        bVar.c(aVarQ);
        return bVar.d();
    }

    @Deprecated
    public static final f1 u(m5 keyTemplate) throws GeneralSecurityException {
        return t(a2.a(keyTemplate.o0()));
    }

    private static List<c> w(q5 keyset) {
        ArrayList arrayList = new ArrayList(keyset.u4());
        for (q5.c cVar : keyset.b7()) {
            int iE1 = cVar.E1();
            try {
                arrayList.add(new c(Q(cVar), J(cVar.getStatus()), iE1, iE1 == keyset.h2(), null));
            } catch (GeneralSecurityException unused) {
                arrayList.add(null);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.google.crypto.tink.internal.q
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public c b() {
        for (c cVar : this.f85628b) {
            if (cVar != null && cVar.a()) {
                if (cVar.getStatus() == a1.f85207b) {
                    return cVar;
                }
                throw new IllegalStateException("Keyset has primary which isn't enabled");
            }
        }
        throw new IllegalStateException("Keyset has no valid primary");
    }

    public <P> P B(h hVar, Class<P> cls) throws GeneralSecurityException {
        if (!(hVar instanceof com.google.crypto.tink.internal.j)) {
            throw new GeneralSecurityException("Currently only subclasses of InternalConfiguration are accepted");
        }
        com.google.crypto.tink.internal.j jVar = (com.google.crypto.tink.internal.j) hVar;
        Class<?> clsB = jVar.b(cls);
        if (clsB != null) {
            return (P) D(jVar, cls, clsB);
        }
        throw new GeneralSecurityException("No wrapper found for ".concat(cls.getName()));
    }

    @Deprecated
    @y5.l(imports = {"com.google.crypto.tink.RegistryConfiguration"}, replacement = "this.getPrimitive(RegistryConfiguration.get(), targetClassObject)")
    public <P> P C(Class<P> cls) throws GeneralSecurityException {
        return (P) B(com.google.crypto.tink.internal.t0.e(), cls);
    }

    public f1 F() throws GeneralSecurityException {
        q5.c cVarBuild;
        c cVar;
        if (this.f85627a == null) {
            throw new GeneralSecurityException("cleartext keyset is not available");
        }
        q5.b bVarHa = q5.ha();
        ArrayList arrayList = new ArrayList(this.f85628b.size());
        int i10 = 0;
        for (c cVar2 : this.f85628b) {
            if (cVar2 == null || !(cVar2.getKey() instanceof q1)) {
                q5.c cVarG0 = this.f85627a.g0(i10);
                j5 j5VarE = E(cVarG0.w7());
                q5.c.a aVarU1 = cVarG0.u1();
                aVarU1.w9(j5VarE);
                cVarBuild = aVarU1.build();
                try {
                    x0 x0VarQ = Q(cVarBuild);
                    int iE1 = cVarBuild.E1();
                    cVar = new c(x0VarQ, J(cVarBuild.getStatus()), iE1, iE1 == this.f85627a.h2(), null);
                } catch (GeneralSecurityException unused) {
                    cVar = null;
                }
            } else {
                x0 x0VarH = ((q1) cVar2.getKey()).h();
                cVar = new c(x0VarH, cVar2.getStatus(), cVar2.getId(), cVar2.a(), null);
                cVarBuild = j(x0VarH, cVar2.getStatus(), cVar2.getId());
            }
            bVarHa.u9(cVarBuild);
            arrayList.add(cVar);
            i10++;
        }
        bVarHa.A9(this.f85627a.h2());
        return new f1(bVarHa.build(), arrayList, this.f85629c);
    }

    @Deprecated
    public com.google.crypto.tink.tinkkey.b K() throws GeneralSecurityException {
        int iH2 = this.f85627a.h2();
        for (q5.c cVar : this.f85627a.b7()) {
            if (cVar.E1() == iH2) {
                return new w5.a(new w5.b(cVar.w7(), b1.c(cVar.e0())), cVar.getStatus(), cVar.E1());
            }
        }
        throw new GeneralSecurityException("No primary key found in keyset.");
    }

    @Deprecated
    public void T(i1 keysetWriter, com.google.crypto.tink.b masterKey) throws GeneralSecurityException, IOException {
        V(keysetWriter, masterKey, new byte[0]);
    }

    @Deprecated
    public void U(i1 writer) throws GeneralSecurityException, IOException {
        h(this.f85627a);
        writer.a(this.f85627a);
    }

    @Deprecated
    public void V(i1 keysetWriter, com.google.crypto.tink.b masterKey, byte[] associatedData) throws GeneralSecurityException, IOException {
        keysetWriter.b(l(this.f85627a, masterKey, associatedData));
    }

    public boolean n(f1 other) {
        if (this.f85628b.size() != other.f85628b.size()) {
            return false;
        }
        boolean z10 = false;
        for (int i10 = 0; i10 < this.f85628b.size(); i10++) {
            c cVar = this.f85628b.get(i10);
            c cVar2 = other.f85628b.get(i10);
            if (cVar == null || cVar2 == null || !cVar.d(cVar2)) {
                return false;
            }
            z10 |= cVar.f85646d;
        }
        return z10;
    }

    @Override // com.google.crypto.tink.internal.q
    public int size() {
        return this.f85628b.size();
    }

    public String toString() {
        return b2.b(this.f85627a).toString();
    }

    @Override // com.google.crypto.tink.internal.q
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public c a(int i10) {
        if (i10 >= 0 && i10 < this.f85628b.size()) {
            return m(i10);
        }
        StringBuilder sbA = o3.a("Invalid index ", i10, " for keyset of size ");
        sbA.append(this.f85628b.size());
        throw new IndexOutOfBoundsException(sbA.toString());
    }

    @Deprecated
    public List<com.google.crypto.tink.tinkkey.b> x() {
        ArrayList arrayList = new ArrayList();
        for (q5.c cVar : this.f85627a.b7()) {
            arrayList.add(new w5.a(new w5.b(cVar.w7(), b1.c(cVar.e0())), cVar.getStatus(), cVar.E1()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    q5 y() {
        return this.f85627a;
    }

    @Deprecated
    public r5 z() {
        return b2.b(this.f85627a);
    }

    private f1(q5 keyset, List<c> entries) {
        this.f85627a = keyset;
        this.f85628b = entries;
        this.f85629c = com.google.crypto.tink.internal.u.f86039b;
    }

    private f1(q5 keyset, List<c> entries, com.google.crypto.tink.internal.u annotations) {
        this.f85627a = keyset;
        this.f85628b = entries;
        this.f85629c = annotations;
    }
}