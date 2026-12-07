package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.c1;
import androidx.datastore.preferences.protobuf.f4;
import androidx.datastore.preferences.protobuf.i1;
import androidx.datastore.preferences.protobuf.i1.b;
import androidx.datastore.preferences.protobuf.i2;
import androidx.datastore.preferences.protobuf.l;
import androidx.datastore.preferences.protobuf.p1;
import androidx.datastore.preferences.protobuf.u4;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: GeneratedMessageLite.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i1<MessageType extends i1<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends androidx.datastore.preferences.protobuf.a<MessageType, BuilderType> {
    private static Map<Object, i1<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected n4 unknownFields = n4.e();
    protected int memoizedSerializedSize = -1;

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44870a;

        static {
            int[] iArr = new int[u4.c.values().length];
            f44870a = iArr;
            try {
                iArr[u4.c.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44870a[u4.c.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class b<MessageType extends i1<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends a.AbstractC0392a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MessageType f44871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected MessageType f44872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected boolean f44873c = false;

        protected b(MessageType messagetype) {
            this.f44871a = messagetype;
            this.f44872b = (MessageType) messagetype.n0(i.NEW_MUTABLE_INSTANCE);
        }

        private void f1(MessageType messagetype, MessageType messagetype2) {
            g3.a().j(messagetype).a(messagetype, messagetype2);
        }

        @Override // androidx.datastore.preferences.protobuf.i2.a
        /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) J1();
            messagetype.getClass();
            if (i1.X0(messagetype, true)) {
                return messagetype;
            }
            throw new UninitializedMessageException(messagetype);
        }

        @Override // androidx.datastore.preferences.protobuf.i2.a
        /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
        public MessageType J1() {
            if (this.f44873c) {
                return this.f44872b;
            }
            this.f44872b.Y0();
            this.f44873c = true;
            return this.f44872b;
        }

        public final BuilderType N0() {
            this.f44872b = (MessageType) this.f44872b.n0(i.NEW_MUTABLE_INSTANCE);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0392a
        /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo0clone() {
            f4.b bVar = (BuilderType) U0().N1();
            bVar.Y0(J1());
            return bVar;
        }

        protected void S0() {
            if (this.f44873c) {
                MessageType messagetype = (MessageType) this.f44872b.n0(i.NEW_MUTABLE_INSTANCE);
                f1(messagetype, this.f44872b);
                this.f44872b = messagetype;
                this.f44873c = false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j2
        /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
        public MessageType U0() {
            return this.f44871a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0392a
        /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
        public BuilderType f0(MessageType messagetype) {
            return (BuilderType) Y0(messagetype);
        }

        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0392a, androidx.datastore.preferences.protobuf.i2.a
        /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
        public BuilderType x6(z zVar, s0 s0Var) throws IOException {
            S0();
            try {
                g3.a().j(this.f44872b).g(this.f44872b, a0.S(zVar), s0Var);
                return this;
            } catch (RuntimeException e10) {
                if (e10.getCause() instanceof IOException) {
                    throw ((IOException) e10.getCause());
                }
                throw e10;
            }
        }

        public BuilderType Y0(MessageType messagetype) {
            S0();
            f1(this.f44872b, messagetype);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0392a
        /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
        public BuilderType k2(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            return (BuilderType) K5(bArr, i10, i11, s0.d());
        }

        @Override // androidx.datastore.preferences.protobuf.j2
        public final boolean b0() {
            return i1.X0(this.f44872b, false);
        }

        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0392a
        /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
        public BuilderType K5(byte[] bArr, int i10, int i11, s0 s0Var) throws InvalidProtocolBufferException {
            S0();
            try {
                g3.a().j(this.f44872b).h(this.f44872b, bArr, i10, i10 + i11, new l.b(s0Var));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
            } catch (IndexOutOfBoundsException unused) {
                throw InvalidProtocolBufferException.l();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i2.a
        public /* bridge */ /* synthetic */ i2.a clear() {
            N0();
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class c<T extends i1<T, ?>> extends androidx.datastore.preferences.protobuf.b<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f44874b;

        public c(T t10) {
            this.f44874b = t10;
        }

        @Override // androidx.datastore.preferences.protobuf.d3
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public T r(z zVar, s0 s0Var) throws InvalidProtocolBufferException {
            return (T) i1.v2(this.f44874b, zVar, s0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.b, androidx.datastore.preferences.protobuf.d3
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public T n(byte[] bArr, int i10, int i11, s0 s0Var) throws InvalidProtocolBufferException {
            return (T) i1.w2(this.f44874b, bArr, i10, i11, s0Var);
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class d<MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>> extends b<MessageType, BuilderType> implements f<MessageType, BuilderType> {
        protected d(MessageType messagetype) {
            super(messagetype);
        }

        private void H1(h<MessageType, ?> hVar) {
            if (hVar.h() != U0()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        private c1<g> s1() {
            c1<g> c1Var = ((e) this.f44872b).extensions;
            if (!c1Var.D()) {
                return c1Var;
            }
            c1 c1VarK = c1Var.clone();
            ((e) this.f44872b).extensions = c1VarK;
            return c1VarK;
        }

        public final <Type> BuilderType E1(q0<MessageType, Type> q0Var, Type type) {
            h<MessageType, ?> hVarF0 = i1.f0(q0Var);
            H1(hVarF0);
            S0();
            s1().O(hVarF0.f44887d, hVarF0.k(type));
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.i1.f
        public final <Type> boolean K(q0<MessageType, Type> q0Var) {
            return ((e) this.f44872b).K(q0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.i1.f
        public final <Type> int Q(q0<MessageType, List<Type>> q0Var) {
            return ((e) this.f44872b).Q(q0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.i1.b
        protected void S0() {
            if (this.f44873c) {
                super.S0();
                MessageType messagetype = this.f44872b;
                ((e) messagetype).extensions = ((e) messagetype).extensions.clone();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i1.f
        public final <Type> Type j(q0<MessageType, List<Type>> q0Var, int i10) {
            return (Type) ((e) this.f44872b).j(q0Var, i10);
        }

        public final <Type> BuilderType l1(q0<MessageType, List<Type>> q0Var, Type type) {
            h<MessageType, ?> hVarF0 = i1.f0(q0Var);
            H1(hVarF0);
            S0();
            s1().h(hVarF0.f44887d, hVarF0.j(type));
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.i1.b
        /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
        public final MessageType J1() {
            if (this.f44873c) {
                return (MessageType) this.f44872b;
            }
            ((e) this.f44872b).extensions.I();
            return (MessageType) super.J1();
        }

        public final <Type> BuilderType o1(q0<MessageType, ?> q0Var) {
            h<MessageType, ?> hVarF0 = i1.f0(q0Var);
            H1(hVarF0);
            S0();
            s1().j(hVarF0.f44887d);
            return this;
        }

        void v1(c1<g> c1Var) {
            S0();
            ((e) this.f44872b).extensions = c1Var;
        }

        @Override // androidx.datastore.preferences.protobuf.i1.f
        public final <Type> Type w(q0<MessageType, Type> q0Var) {
            return (Type) ((e) this.f44872b).w(q0Var);
        }

        public final <Type> BuilderType x1(q0<MessageType, List<Type>> q0Var, int i10, Type type) {
            h<MessageType, ?> hVarF0 = i1.f0(q0Var);
            H1(hVarF0);
            S0();
            s1().P(hVarF0.f44887d, i10, hVarF0.j(type));
            return this;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class e<MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>> extends i1<MessageType, BuilderType> implements f<MessageType, BuilderType> {
        protected c1<g> extensions = c1.s();

        /* JADX INFO: compiled from: GeneratedMessageLite.java */
        protected class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator<Map.Entry<g, Object>> f44875a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Map.Entry<g, Object> f44876b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final boolean f44877c;

            /* synthetic */ a(e eVar, boolean z10, a aVar) {
                this(z10);
            }

            public void a(int i10, CodedOutputStream codedOutputStream) throws IOException {
                while (true) {
                    Map.Entry<g, Object> entry = this.f44876b;
                    if (entry == null || entry.getKey().f44880b >= i10) {
                        return;
                    }
                    g key = this.f44876b.getKey();
                    if (this.f44877c && key.f44881c.a() == u4.c.MESSAGE && !key.f44882d) {
                        codedOutputStream.P1(key.f44880b, (i2) this.f44876b.getValue());
                    } else {
                        c1.T(key, this.f44876b.getValue(), codedOutputStream);
                    }
                    if (this.f44875a.hasNext()) {
                        this.f44876b = this.f44875a.next();
                    } else {
                        this.f44876b = null;
                    }
                }
            }

            private a(boolean z10) {
                Iterator itH = e.this.extensions.H();
                this.f44875a = itH;
                if (itH.hasNext()) {
                    this.f44876b = (Map.Entry) itH.next();
                }
                this.f44877c = z10;
            }
        }

        private void B2(z zVar, h<?, ?> hVar, s0 s0Var, int i10) throws IOException {
            L2(zVar, s0Var, hVar, (i10 << 3) | 2, i10);
        }

        private void H2(w wVar, s0 s0Var, h<?, ?> hVar) throws IOException {
            i2 i2Var = (i2) this.extensions.u(hVar.f44887d);
            i2.a aVarU1 = i2Var != null ? i2Var.u1() : null;
            if (aVarU1 == null) {
                aVarU1 = hVar.c().N1();
            }
            aVarU1.N6(wVar, s0Var);
            C2().O(hVar.f44887d, hVar.j(aVarU1.build()));
        }

        private <MessageType extends i2> void I2(MessageType messagetype, z zVar, s0 s0Var) throws IOException {
            int iZ = 0;
            w wVarX = null;
            h<?, ?> hVarC = null;
            while (true) {
                int iY = zVar.Y();
                if (iY == 0) {
                    break;
                }
                if (iY == u4.f45166s) {
                    iZ = zVar.Z();
                    if (iZ != 0) {
                        hVarC = s0Var.c(messagetype, iZ);
                    }
                } else if (iY == u4.f45167t) {
                    if (iZ == 0 || hVarC == null) {
                        wVarX = zVar.x();
                    } else {
                        B2(zVar, hVarC, s0Var, iZ);
                        wVarX = null;
                    }
                } else if (!zVar.g0(iY)) {
                    break;
                }
            }
            zVar.a(u4.f45165r);
            if (wVarX == null || iZ == 0) {
                return;
            }
            if (hVarC != null) {
                H2(wVarX, s0Var, hVarC);
            } else {
                Z0(iZ, wVarX);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private boolean L2(z zVar, s0 s0Var, h<?, ?> hVar, int i10, int i11) throws IOException {
            boolean z10;
            boolean z11;
            Object objBuild;
            i2 i2Var;
            int i12 = i10 & 7;
            if (hVar != null) {
                if (i12 == c1.A(hVar.f44887d.f44881c, false)) {
                    z10 = false;
                    z11 = false;
                } else {
                    g gVar = hVar.f44887d;
                    if (gVar.f44882d && gVar.f44881c.c()) {
                        u4.b bVar = hVar.f44887d.f44881c;
                        if (i12 == 2) {
                            z10 = false;
                            z11 = true;
                        }
                    } else {
                        z11 = false;
                        z10 = true;
                    }
                }
            }
            if (z10) {
                return y2(i10, zVar);
            }
            C2();
            if (z11) {
                int iT = zVar.t(zVar.N());
                if (hVar.f44887d.f44881c == u4.b.ENUM) {
                    while (zVar.f() > 0) {
                        p1.c cVarA = hVar.f44887d.f44879a.a(zVar.z());
                        if (cVarA == null) {
                            return true;
                        }
                        this.extensions.h(hVar.f44887d, hVar.j(cVarA));
                    }
                } else {
                    while (zVar.f() > 0) {
                        this.extensions.h(hVar.f44887d, c1.N(zVar, hVar.f44887d.f44881c, false));
                    }
                }
                zVar.s(iT);
                return true;
            }
            int i13 = a.f44870a[hVar.f44887d.f44881c.a().ordinal()];
            if (i13 == 1) {
                g gVar2 = hVar.f44887d;
                i2.a aVarU1 = (gVar2.f44882d || (i2Var = (i2) this.extensions.u(gVar2)) == null) ? null : i2Var.u1();
                if (aVarU1 == null) {
                    aVarU1 = hVar.c().N1();
                }
                if (hVar.f44887d.f44881c == u4.b.GROUP) {
                    zVar.E(hVar.d(), aVarU1, s0Var);
                } else {
                    zVar.I(aVarU1, s0Var);
                }
                objBuild = aVarU1.build();
            } else if (i13 != 2) {
                objBuild = c1.N(zVar, hVar.f44887d.f44881c, false);
            } else {
                int iZ = zVar.z();
                p1.c cVarA2 = hVar.f44887d.f44879a.a(iZ);
                if (cVarA2 == null) {
                    f1(i11, iZ);
                    return true;
                }
                objBuild = cVarA2;
            }
            g gVar3 = hVar.f44887d;
            if (gVar3.f44882d) {
                this.extensions.h(gVar3, hVar.j(objBuild));
                return true;
            }
            this.extensions.O(gVar3, hVar.j(objBuild));
            return true;
        }

        private void O2(h<MessageType, ?> hVar) {
            if (hVar.h() != U0()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        c1<g> C2() {
            if (this.extensions.D()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        protected boolean D2() {
            return this.extensions.E();
        }

        protected int E2() {
            return this.extensions.z();
        }

        protected int F2() {
            return this.extensions.v();
        }

        protected final void G2(MessageType messagetype) {
            if (this.extensions.D()) {
                this.extensions = this.extensions.clone();
            }
            this.extensions.J(messagetype.extensions);
        }

        protected e<MessageType, BuilderType>.a J2() {
            return new a(this, false, null);
        }

        @Override // androidx.datastore.preferences.protobuf.i1.f
        public final <Type> boolean K(q0<MessageType, Type> q0Var) {
            q0Var.getClass();
            h<MessageType, ?> hVar = (h) q0Var;
            O2(hVar);
            return this.extensions.B(hVar.f44887d);
        }

        protected e<MessageType, BuilderType>.a K2() {
            return new a(this, true, null);
        }

        protected <MessageType extends i2> boolean M2(MessageType messagetype, z zVar, s0 s0Var, int i10) throws IOException {
            int i11 = i10 >>> 3;
            return L2(zVar, s0Var, s0Var.c(messagetype, i11), i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.i1, androidx.datastore.preferences.protobuf.i2
        public /* bridge */ /* synthetic */ i2.a N1() {
            return N1();
        }

        protected <MessageType extends i2> boolean N2(MessageType messagetype, z zVar, s0 s0Var, int i10) throws IOException {
            if (i10 != u4.f45164q) {
                return (i10 & 7) == 2 ? M2(messagetype, zVar, s0Var, i10) : zVar.g0(i10);
            }
            I2(messagetype, zVar, s0Var);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.i1.f
        public final <Type> int Q(q0<MessageType, List<Type>> q0Var) {
            q0Var.getClass();
            h<MessageType, ?> hVar = (h) q0Var;
            O2(hVar);
            return this.extensions.y(hVar.f44887d);
        }

        @Override // androidx.datastore.preferences.protobuf.i1, androidx.datastore.preferences.protobuf.j2
        public /* bridge */ /* synthetic */ i2 U0() {
            return U0();
        }

        @Override // androidx.datastore.preferences.protobuf.i1.f
        public final <Type> Type j(q0<MessageType, List<Type>> q0Var, int i10) {
            q0Var.getClass();
            h<MessageType, ?> hVar = (h) q0Var;
            O2(hVar);
            return (Type) hVar.i(this.extensions.x(hVar.f44887d, i10));
        }

        @Override // androidx.datastore.preferences.protobuf.i1, androidx.datastore.preferences.protobuf.i2
        public /* bridge */ /* synthetic */ i2.a u1() {
            return u1();
        }

        @Override // androidx.datastore.preferences.protobuf.i1.f
        public final <Type> Type w(q0<MessageType, Type> q0Var) {
            q0Var.getClass();
            h<MessageType, ?> hVar = (h) q0Var;
            O2(hVar);
            Object objU = this.extensions.u(hVar.f44887d);
            return objU == null ? hVar.f44885b : (Type) hVar.g(objU);
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public interface f<MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>> extends j2 {
        <Type> boolean K(q0<MessageType, Type> q0Var);

        <Type> int Q(q0<MessageType, List<Type>> q0Var);

        <Type> Type j(q0<MessageType, List<Type>> q0Var, int i10);

        <Type> Type w(q0<MessageType, Type> q0Var);
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    static final class g implements c1.c<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p1.d<?> f44879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f44880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final u4.b f44881c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f44882d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f44883e;

        g(p1.d<?> dVar, int i10, u4.b bVar, boolean z10, boolean z11) {
            this.f44879a = dVar;
            this.f44880b = i10;
            this.f44881c = bVar;
            this.f44882d = z10;
            this.f44883e = z11;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(g gVar) {
            return this.f44880b - gVar.f44880b;
        }

        @Override // androidx.datastore.preferences.protobuf.c1.c
        public int getNumber() {
            return this.f44880b;
        }

        @Override // androidx.datastore.preferences.protobuf.c1.c
        public p1.d<?> l0() {
            return this.f44879a;
        }

        @Override // androidx.datastore.preferences.protobuf.c1.c
        public u4.b m0() {
            return this.f44881c;
        }

        @Override // androidx.datastore.preferences.protobuf.c1.c
        public u4.c n0() {
            return this.f44881c.a();
        }

        @Override // androidx.datastore.preferences.protobuf.c1.c
        public boolean o0() {
            return this.f44882d;
        }

        @Override // androidx.datastore.preferences.protobuf.c1.c
        public boolean p0() {
            return this.f44883e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.c1.c
        public i2.a r1(i2.a aVar, i2 i2Var) {
            return ((b) aVar).Y0((i1) i2Var);
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class h<ContainingType extends i2, Type> extends q0<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ContainingType f44884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Type f44885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i2 f44886c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final g f44887d;

        h(ContainingType containingtype, Type type, i2 i2Var, g gVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (gVar.f44881c == u4.b.MESSAGE && i2Var == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f44884a = containingtype;
            this.f44885b = type;
            this.f44886c = i2Var;
            this.f44887d = gVar;
        }

        @Override // androidx.datastore.preferences.protobuf.q0
        public Type a() {
            return this.f44885b;
        }

        @Override // androidx.datastore.preferences.protobuf.q0
        public u4.b b() {
            return this.f44887d.f44881c;
        }

        @Override // androidx.datastore.preferences.protobuf.q0
        public i2 c() {
            return this.f44886c;
        }

        @Override // androidx.datastore.preferences.protobuf.q0
        public int d() {
            return this.f44887d.f44880b;
        }

        @Override // androidx.datastore.preferences.protobuf.q0
        public boolean f() {
            return this.f44887d.f44882d;
        }

        Object g(Object obj) {
            g gVar = this.f44887d;
            if (!gVar.f44882d) {
                return i(obj);
            }
            if (gVar.f44881c.a() != u4.c.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(i(it.next()));
            }
            return arrayList;
        }

        public ContainingType h() {
            return this.f44884a;
        }

        Object i(Object obj) {
            return this.f44887d.f44881c.a() == u4.c.ENUM ? this.f44887d.f44879a.a(((Integer) obj).intValue()) : obj;
        }

        Object j(Object obj) {
            return this.f44887d.f44881c.a() == u4.c.ENUM ? Integer.valueOf(((p1.c) obj).getNumber()) : obj;
        }

        Object k(Object obj) {
            g gVar = this.f44887d;
            if (!gVar.f44882d) {
                return j(obj);
            }
            if (gVar.f44881c.a() != u4.c.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(j(it.next()));
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public enum i {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    protected static final class j implements Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f44888d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f44889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f44890b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f44891c;

        j(i2 i2Var) {
            Class<?> cls = i2Var.getClass();
            this.f44889a = cls;
            this.f44890b = cls.getName();
            this.f44891c = i2Var.o0();
        }

        public static j a(i2 i2Var) {
            return new j(i2Var);
        }

        @Deprecated
        private Object c() throws ObjectStreamException {
            try {
                Field declaredField = d().getDeclaredField("defaultInstance");
                declaredField.setAccessible(true);
                return ((i2) declaredField.get(null)).N1().W0(this.f44891c).J1();
            } catch (InvalidProtocolBufferException e10) {
                throw new RuntimeException("Unable to understand proto buffer", e10);
            } catch (ClassNotFoundException e11) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.f44890b, e11);
            } catch (IllegalAccessException e12) {
                throw new RuntimeException("Unable to call parsePartialFrom", e12);
            } catch (NoSuchFieldException e13) {
                throw new RuntimeException("Unable to find defaultInstance in " + this.f44890b, e13);
            } catch (SecurityException e14) {
                throw new RuntimeException("Unable to call defaultInstance in " + this.f44890b, e14);
            }
        }

        private Class<?> d() throws ClassNotFoundException {
            Class<?> cls = this.f44889a;
            return cls != null ? cls : Class.forName(this.f44890b);
        }

        protected Object b() throws ObjectStreamException {
            try {
                Field declaredField = d().getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                return ((i2) declaredField.get(null)).N1().W0(this.f44891c).J1();
            } catch (InvalidProtocolBufferException e10) {
                throw new RuntimeException("Unable to understand proto buffer", e10);
            } catch (ClassNotFoundException e11) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.f44890b, e11);
            } catch (IllegalAccessException e12) {
                throw new RuntimeException("Unable to call parsePartialFrom", e12);
            } catch (NoSuchFieldException unused) {
                return c();
            } catch (SecurityException e13) {
                throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.f44890b, e13);
            }
        }
    }

    protected static p1.g B0() {
        return n1.i();
    }

    protected static p1.i D0() {
        return z1.i();
    }

    public static <ContainingType extends i2, Type> h<ContainingType, Type> E1(ContainingType containingtype, i2 i2Var, p1.d<?> dVar, int i10, u4.b bVar, boolean z10, Class cls) {
        return new h<>(containingtype, Collections.EMPTY_LIST, i2Var, new g(dVar, i10, bVar, true, z10), cls);
    }

    public static <ContainingType extends i2, Type> h<ContainingType, Type> H1(ContainingType containingtype, Type type, i2 i2Var, p1.d<?> dVar, int i10, u4.b bVar, Class cls) {
        return new h<>(containingtype, type, i2Var, new g(dVar, i10, bVar, false, false), cls);
    }

    protected static <E> p1.k<E> K0() {
        return h3.e();
    }

    protected static <T extends i1<T, ?>> T L1(T t10, InputStream inputStream) throws InvalidProtocolBufferException {
        T t11 = (T) r2(t10, inputStream, s0.d());
        i0(t11);
        return t11;
    }

    private final void N0() {
        if (this.unknownFields == n4.e()) {
            this.unknownFields = n4.p();
        }
    }

    protected static <T extends i1<T, ?>> T O1(T t10, InputStream inputStream, s0 s0Var) throws InvalidProtocolBufferException {
        T t11 = (T) r2(t10, inputStream, s0Var);
        i0(t11);
        return t11;
    }

    static <T extends i1<?, ?>> T P0(Class<T> cls) {
        T t10 = (T) defaultInstanceMap.get(cls);
        if (t10 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t10 = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (t10 != null) {
            return t10;
        }
        T t11 = (T) ((i1) q4.j(cls)).U0();
        if (t11 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t11);
        return t11;
    }

    static Method T0(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e10);
        }
    }

    protected static <T extends i1<T, ?>> T T1(T t10, w wVar) throws InvalidProtocolBufferException {
        T t11 = (T) U1(t10, wVar, s0.d());
        i0(t11);
        return t11;
    }

    protected static <T extends i1<T, ?>> T U1(T t10, w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        T t11 = (T) s2(t10, wVar, s0Var);
        i0(t11);
        return t11;
    }

    static Object V0(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static <T extends i1<T, ?>> T V1(T t10, z zVar) throws InvalidProtocolBufferException {
        return (T) a2(t10, zVar, s0.d());
    }

    protected static final <T extends i1<T, ?>> boolean X0(T t10, boolean z10) {
        byte bByteValue = ((Byte) t10.n0(i.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        g3 g3VarA = g3.a();
        g3VarA.getClass();
        boolean zB = g3VarA.i(t10.getClass()).b(t10);
        if (z10) {
            t10.p0(i.SET_MEMOIZED_IS_INITIALIZED, zB ? t10 : null);
        }
        return zB;
    }

    protected static <T extends i1<T, ?>> T a2(T t10, z zVar, s0 s0Var) throws InvalidProtocolBufferException {
        T t11 = (T) v2(t10, zVar, s0Var);
        i0(t11);
        return t11;
    }

    protected static <T extends i1<T, ?>> T d2(T t10, InputStream inputStream) throws InvalidProtocolBufferException {
        T t11 = (T) v2(t10, z.k(inputStream, 4096), s0.d());
        i0(t11);
        return t11;
    }

    protected static <T extends i1<T, ?>> T e2(T t10, InputStream inputStream, s0 s0Var) throws InvalidProtocolBufferException {
        T t11 = (T) v2(t10, z.k(inputStream, 4096), s0Var);
        i0(t11);
        return t11;
    }

    static h f0(q0 q0Var) {
        q0Var.getClass();
        return (h) q0Var;
    }

    protected static <T extends i1<T, ?>> T f2(T t10, ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (T) h2(t10, byteBuffer, s0.d());
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.datastore.preferences.protobuf.p1$a] */
    protected static p1.a g1(p1.a aVar) {
        int size = aVar.size();
        return aVar.a2(size == 0 ? 10 : size * 2);
    }

    private static <MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>, T> h<MessageType, T> h0(q0<MessageType, T> q0Var) {
        q0Var.getClass();
        return (h) q0Var;
    }

    protected static <T extends i1<T, ?>> T h2(T t10, ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        T t11 = (T) a2(t10, z.o(byteBuffer, false), s0Var);
        i0(t11);
        return t11;
    }

    private static <T extends i1<T, ?>> T i0(T t10) throws InvalidProtocolBufferException {
        if (t10 == null || X0(t10, true)) {
            return t10;
        }
        InvalidProtocolBufferException invalidProtocolBufferExceptionA = t10.a0().a();
        invalidProtocolBufferExceptionA.j(t10);
        throw invalidProtocolBufferExceptionA;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.datastore.preferences.protobuf.p1$b] */
    protected static p1.b l1(p1.b bVar) {
        int size = bVar.size();
        return bVar.a2(size == 0 ? 10 : size * 2);
    }

    protected static <T extends i1<T, ?>> T l2(T t10, byte[] bArr) throws InvalidProtocolBufferException {
        T t11 = (T) w2(t10, bArr, 0, bArr.length, s0.d());
        i0(t11);
        return t11;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.datastore.preferences.protobuf.p1$f] */
    protected static p1.f m1(p1.f fVar) {
        int size = fVar.size();
        return fVar.a2(size == 0 ? 10 : size * 2);
    }

    protected static <T extends i1<T, ?>> T m2(T t10, byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        T t11 = (T) w2(t10, bArr, 0, bArr.length, s0Var);
        i0(t11);
        return t11;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.datastore.preferences.protobuf.p1$g] */
    protected static p1.g o1(p1.g gVar) {
        int size = gVar.size();
        return gVar.a2(size == 0 ? 10 : size * 2);
    }

    private static <T extends i1<T, ?>> T r2(T t10, InputStream inputStream, s0 s0Var) throws InvalidProtocolBufferException {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            z zVarK = z.k(new a.AbstractC0392a.C0393a(inputStream, z.O(i10, inputStream)), 4096);
            T t11 = (T) v2(t10, zVarK, s0Var);
            try {
                zVarK.a(0);
                return t11;
            } catch (InvalidProtocolBufferException e10) {
                throw e10.j(t11);
            }
        } catch (IOException e11) {
            throw new InvalidProtocolBufferException(e11.getMessage());
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.datastore.preferences.protobuf.p1$i] */
    protected static p1.i s1(p1.i iVar) {
        int size = iVar.size();
        return iVar.a2(size == 0 ? 10 : size * 2);
    }

    private static <T extends i1<T, ?>> T s2(T t10, w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        z zVarU = wVar.U();
        T t11 = (T) v2(t10, zVarU, s0Var);
        try {
            zVarU.a(0);
            return t11;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.j(t11);
        }
    }

    protected static <T extends i1<T, ?>> T t2(T t10, z zVar) throws InvalidProtocolBufferException {
        return (T) v2(t10, zVar, s0.d());
    }

    protected static p1.a u0() {
        return s.i();
    }

    protected static <E> p1.k<E> v1(p1.k<E> kVar) {
        int size = kVar.size();
        return kVar.a2(size == 0 ? 10 : size * 2);
    }

    static <T extends i1<T, ?>> T v2(T t10, z zVar, s0 s0Var) throws InvalidProtocolBufferException {
        T t11 = (T) t10.n0(i.NEW_MUTABLE_INSTANCE);
        try {
            n3 n3VarJ = g3.a().j(t11);
            n3VarJ.g(t11, a0.S(zVar), s0Var);
            n3VarJ.c(t11);
            return t11;
        } catch (IOException e10) {
            if (e10.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e10.getCause());
            }
            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e10.getMessage());
            invalidProtocolBufferException.j(t11);
            throw invalidProtocolBufferException;
        } catch (RuntimeException e11) {
            if (e11.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e11.getCause());
            }
            throw e11;
        }
    }

    static <T extends i1<T, ?>> T w2(T t10, byte[] bArr, int i10, int i11, s0 s0Var) throws InvalidProtocolBufferException {
        T t11 = (T) t10.n0(i.NEW_MUTABLE_INSTANCE);
        try {
            n3 n3VarJ = g3.a().j(t11);
            n3VarJ.h(t11, bArr, i10, i10 + i11, new l.b(s0Var));
            n3VarJ.c(t11);
            if (t11.memoizedHashCode == 0) {
                return t11;
            }
            throw new RuntimeException();
        } catch (IOException e10) {
            if (e10.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e10.getCause());
            }
            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e10.getMessage());
            invalidProtocolBufferException.j(t11);
            throw invalidProtocolBufferException;
        } catch (IndexOutOfBoundsException unused) {
            InvalidProtocolBufferException invalidProtocolBufferExceptionL = InvalidProtocolBufferException.l();
            invalidProtocolBufferExceptionL.j(t11);
            throw invalidProtocolBufferExceptionL;
        }
    }

    private static <T extends i1<T, ?>> T x2(T t10, byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        T t11 = (T) w2(t10, bArr, 0, bArr.length, s0Var);
        i0(t11);
        return t11;
    }

    protected static p1.b y0() {
        return c0.i();
    }

    protected static Object y1(i2 i2Var, String str, Object[] objArr) {
        return new k3(i2Var, str, objArr);
    }

    protected static p1.f z0() {
        return e1.i();
    }

    protected static <T extends i1<?, ?>> void z2(Class<T> cls, T t10) {
        defaultInstanceMap.put(cls, t10);
    }

    @Override // androidx.datastore.preferences.protobuf.i2
    /* JADX INFO: renamed from: A2, reason: merged with bridge method [inline-methods] */
    public final BuilderType u1() {
        BuilderType buildertype = (BuilderType) n0(i.NEW_BUILDER);
        buildertype.Y0(this);
        return buildertype;
    }

    @Override // androidx.datastore.preferences.protobuf.i2
    public int F1() {
        if (this.memoizedSerializedSize == -1) {
            g3 g3VarA = g3.a();
            g3VarA.getClass();
            this.memoizedSerializedSize = g3VarA.i(getClass()).d(this);
        }
        return this.memoizedSerializedSize;
    }

    @Override // androidx.datastore.preferences.protobuf.j2
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public final MessageType U0() {
        return (MessageType) n0(i.GET_DEFAULT_INSTANCE);
    }

    @Override // androidx.datastore.preferences.protobuf.a
    int X() {
        return this.memoizedSerializedSize;
    }

    protected void Y0() {
        g3 g3VarA = g3.a();
        g3VarA.getClass();
        g3VarA.i(getClass()).c(this);
    }

    protected void Z0(int i10, w wVar) {
        N0();
        this.unknownFields.m(i10, wVar);
    }

    @Override // androidx.datastore.preferences.protobuf.j2
    public final boolean b0() {
        return X0(this, true);
    }

    protected final void b1(n4 n4Var) {
        this.unknownFields = n4.o(this.unknownFields, n4Var);
    }

    @Override // androidx.datastore.preferences.protobuf.a
    void e0(int i10) {
        this.memoizedSerializedSize = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!U0().getClass().isInstance(obj)) {
            return false;
        }
        g3 g3VarA = g3.a();
        g3VarA.getClass();
        return g3VarA.i(getClass()).equals(this, (i1) obj);
    }

    protected void f1(int i10, int i11) {
        N0();
        this.unknownFields.n(i10, i11);
    }

    Object g0() throws Exception {
        return n0(i.BUILD_MESSAGE_INFO);
    }

    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        g3 g3VarA = g3.a();
        g3VarA.getClass();
        int iHashCode = g3VarA.i(getClass()).hashCode(this);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    protected final <MessageType extends i1<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType j0() {
        return (BuilderType) n0(i.NEW_BUILDER);
    }

    protected final <MessageType extends i1<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType l0(MessageType messagetype) {
        return (BuilderType) j0().Y0(messagetype);
    }

    protected Object n0(i iVar) {
        return q0(iVar, null, null);
    }

    protected Object p0(i iVar, Object obj) {
        return q0(iVar, obj, null);
    }

    @Override // androidx.datastore.preferences.protobuf.i2
    public final d3<MessageType> p2() {
        return (d3) n0(i.GET_PARSER);
    }

    protected abstract Object q0(i iVar, Object obj, Object obj2);

    @Override // androidx.datastore.preferences.protobuf.i2
    public void q2(CodedOutputStream codedOutputStream) throws IOException {
        g3 g3VarA = g3.a();
        g3VarA.getClass();
        g3VarA.i(getClass()).f(this, b0.T(codedOutputStream));
    }

    public String toString() {
        return k2.e(this, super.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.i2
    /* JADX INFO: renamed from: x1, reason: merged with bridge method [inline-methods] */
    public final BuilderType N1() {
        return (BuilderType) n0(i.NEW_BUILDER);
    }

    protected boolean y2(int i10, z zVar) throws IOException {
        if ((i10 & 7) == 4) {
            return false;
        }
        N0();
        return this.unknownFields.k(i10, zVar);
    }
}