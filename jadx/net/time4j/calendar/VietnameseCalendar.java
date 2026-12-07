package net.time4j.calendar;

import androidx.media3.common.PlaybackException;
import com.amap.api.services.core.AMapException;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import net.time4j.calendar.d;
import net.time4j.calendar.j;
import net.time4j.calendar.n;
import net.time4j.calendar.r0;
import net.time4j.engine.j0;
import net.time4j.g1;
import net.time4j.i1;
import net.time4j.w0;

/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("vietnam")
public final class VietnameseCalendar extends j<d, VietnameseCalendar> implements net.time4j.format.h {
    private static final h<VietnameseCalendar> A;
    private static final net.time4j.engine.j0<d, VietnameseCalendar> B;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f112991p = {4450, 2, 4452, 6, 4455, 4, 4458, 3, 4460, 7, 4463, 5, 4466, 4, 4468, 9, 4471, 6, 4474, 4, 4477, 3, 4479, 7, 4482, 5, 4485, 4, 4487, 8, 4490, 7, 4493, 5, 4496, 3, 4498, 8, 4501, 5, 4504, 4, 4506, 10, 4509, 6, 4512, 5, 4515, 3, 4517, 7, 4520, 5, 4523, 4, 4526, 2, 4528, 6, 4531, 5, 4534, 3, 4536, 8, 4539, 5, 4542, 4, 4545, 2, 4547, 6, 4550, 5, 4553, 3, 4555, 7, 4558, 6, 4561, 4, 4564, 2, 4566, 6, 4569, 5, 4572, 3, 4574, 7, 4577, 6, 4580, 4, 4583, 2, 4585, 7, 4588, 5, 4591, 3, 4593, 8, 4596, 6, 4599, 4, 4602, 3, 4604, 7, 4607, 5, 4610, 4, 4612, 8, 4615, 6, 4618, 4, 4621, 2, 4623, 7, 4626, 5, 4629, 3, 4631, 8, 4634, 5, 4637, 4, 4640, 2, 4642, 7, 4645, 5, 4648, 4, 4650, 9, 4653, 6, 4656, 4, 4659, 2, 4661, 6, 4664, 5, 4667, 3, 4669, 11, 4672, 6, 4675, 5, 4678, 2, 4680, 7, 4683, 5, 4686, 3, 4688, 8, 4691, 6, 4694, 4, 4697, 3, 4699, 7, 4702, 5, 4705, 4, 4707, 8, 4710, 6, 4713, 4, 4716, 3, 4718, 7, 4721, 5, 4724, 4, 4726, 8, 4729, 6, 4732, 4, 4735, 2, 4737, 7, 4740, 5, 4743, 4, 4745, 9, 4748, 6, 4751, 4, 4754, 3, 4756, 7, 4759, 5, 4762, 4, 4764, 11, 4767, 6, 4770, 5, 4773, 2, 4775, 7, 4778, 5, 4781, 4, 4784, 1, 4786, 6, 4789, 5, 4792, 3, 4794, 7, 4797, 6, 4800, 4, 4802, 10, 4805, 6, 4808, 5, 4811, 3, 4813, 7, 4816, 6, 4819, 4, 4822, 2, 4824, 6, 4827, 5, 4830, 3, 4832, 7, 4835, 6, 4838, 4, 4840, 9, 4843, 6, 4846, 4, 4849, 3, 4851, 7, 4854, 5, 4857, 4, 4859, 11, 4862, 7, 4865, 5, 4868, 3, 4870, 8, 4873, 5, 4876, 4, 4878, 11, 4881, 6, 4884, 5, 4887, 3, 4889, 7, 4892, 6, 4895, 4, 4898, 1, 4900, 6, 4903, 5, 4906, 3, 4908, 8, 4911, 6, 4914, 4, 4917, 2, 4919, 6, 4922, 5, 4925, 3, 4927, 7, 4930, 6, 4933, 4, 4936, 2, 4938, 6, 4941, 5, 4944, 3, 4946, 7, 4949, 6, 4952, 4, 4954, 10, 4957, 7, 4960, 5, 4963, 3, 4965, 8, 4968, 6, 4971, 4, 4974, 3, 4976, 7, 4979, 5, 4982, 4, 4984, 8, 4987, 6, 4990, 5, 4993, 1, 4995, 7, 4998, 5, PlaybackException.f47538p0, 4, PlaybackException.Q1, 8, 5006, 6, 5009, 5, 5012, 2, 5014, 7, 5017, 5, 5020, 4, 5022, 10, 5025, 6, 5028, 4, 5031, 2, 5033, 6, 5036, 5, 5039, 3, 5041, 7, 5044, 6, 5047, 5, 5050, 2, 5052, 7, 5055, 5, 5058, 3, 5060, 8, 5063, 6, 5066, 4, 5069, 3, 5071, 7, 5074, 5, 5077, 4, 5079, 8, 5082, 7, 5085, 5, 5088, 3, 5090, 8, 5093, 5, 5096, 4, 5098, 8, 5101, 6, 5104, 5, 5107, 3, 5109, 7, 5112, 5, 5115, 4, 5117, 10, 5120, 6, 5123, 5, 5126, 3, 5128, 7, 5131, 5, 5134, 4, 5136, 10, 5139, 6, 5142, 5, 5145, 2, 5147, 7, 5150, 6, 5153, 4, 5156, 1, 5158, 6, 5161, 5, 5164, 3, 5166, 7, 5169, 6, 5172, 4, 5174, 10, 5177, 7, 5180, 5, 5183, 3, 5185, 7, 5188, 6, 5191, 4, 5193, 8, 5196, 7, 5199, 5, 5202, 3, 5204, 7, 5207, 6, 5210, 4, 5212, 10, 5215, 6, 5218, 5, 5221, 3, 5223, 7, 5226, 5, 5229, 4, 5231, 9, 5234, 7, 5237, 5, 5240, 3, 5242, 8, 5245, 6, 5248, 4, 5250, 11, 5253, 6, 5256, 5, 5259, 3, 5261, 8, 5264, 6, 5267, 5, 5270, 1, 5272, 7, 5275, 5, 5278, 3, 5280, 8, 5283, 6, 5286, 4, 5289, 2, 5291, 7, 5294, 5, 5297, 3, 5299, 7, 5302, 6, 5305, 4, 5308, 3, 5310, 7, 5313, 5, 5316, 3, 5318, 7, 5321, 6, 5324, 4, 5327, 2, 5329, 7, 5332, 5, 5335, 3, 5337, 8, 5340, 6, 5343, 4, 5346, 3, 5348, 7, 5351, 5, 5354, 4, 5356, 9, 5359, 6, 5362, 5, 5364, 11, 5367, 7, 5370, 5, 5373, 4, 5375, 9, 5378, 6, 5381, 5, 5384, 2, 5386, 7, 5389, 6, 5392, 4, 5394, 8, 5397, 6, 5400, 5, 5403, 3, 5405, 7, 5408, 6, 5411, 3, 5413, 8, 5416, 6, 5419, 5, 5422, 3, 5424, 7, 5427, 6, 5430, 3, 5432, 8, 5435, 6, 5438, 4, 5441, 3, 5443, 7, 5446, 6, 5449, 4, 5451, 9, 5454, 7, 5457, 5, 5460, 3, 5462, 8, 5465, 5, 5468, 4, 5470, 9, 5473, 6, 5476, 5, 5479, 3, 5481, 8, 5484, 6, 5487, 5, 5489, 9, 5492, 7, 5495, 5, 5498, 3, 5500, 7, 5503, 6, 5506, 4, 5508, 10, 5511, 6, 5514, 5, 5517, 3, 5519, 7, 5522, 6, 5525, 4, 5527, 10, 5530, 6, 5533, 5, 5536, 3, 5538, 7, 5541, 6, 5544, 4, 5546, 11, 5549, 7, 5552, 5, 5555, 3, 5557, 8, 5560, 6, 5563, 4, 5565, 9, 5568, 7, 5571, 5, 5574, 4, 5576, 8, 5579, 6, 5582, 4, 5584, 8, 5587, 7, 5590, 5, 5593, 4, 5595, 8, 5598, 6, 5601, 4, 5603, 10, 5606, 7, 5609, 5, 5612, 3, 5614, 8, 5617, 6, 5620, 4, 5622, 10, 5625, 6, 5628, 5, 5631, 3, 5633, 8, 5636, 6};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final net.time4j.engine.q<Integer> f112992q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @net.time4j.engine.d0(format = "U")
    public static final net.time4j.format.v<g> f112993r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final net.time4j.engine.q<n0> f112994s;
    private static final long serialVersionUID = -3151525803739185874L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final net.time4j.format.v<l> f112995t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final o0<Integer, VietnameseCalendar> f112996u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final o0<Integer, VietnameseCalendar> f112997v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final o0<Integer, VietnameseCalendar> f112998w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final o0<g1, VietnameseCalendar> f112999x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final r0<VietnameseCalendar> f113000y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @net.time4j.engine.d0(format = "F")
    public static final g0<VietnameseCalendar> f113001z;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f113002b = 16;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f113003a;

        public SPX() {
        }

        private VietnameseCalendar a(ObjectInput objectInput) throws IOException {
            byte b10 = objectInput.readByte();
            byte b11 = objectInput.readByte();
            byte b12 = objectInput.readByte();
            boolean z10 = objectInput.readBoolean();
            byte b13 = objectInput.readByte();
            l lVarF = l.f(b12);
            if (z10) {
                lVarF = lVarF.g();
            }
            return VietnameseCalendar.a1(b10, b11, lVarF, b13);
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            j jVar = (j) this.f113003a;
            objectOutput.writeByte(jVar.t0());
            objectOutput.writeByte(jVar.J0().getNumber());
            objectOutput.writeByte(jVar.B0().getNumber());
            objectOutput.writeBoolean(jVar.B0().e());
            objectOutput.writeByte(jVar.w());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f113003a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readByte() != 16) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f113003a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(16);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f113003a = obj;
        }
    }

    static class a implements net.time4j.engine.t<VietnameseCalendar, net.time4j.engine.l<VietnameseCalendar>> {
        a() {
        }

        public net.time4j.engine.l<VietnameseCalendar> a(VietnameseCalendar vietnameseCalendar) {
            return VietnameseCalendar.A;
        }

        @Override // net.time4j.engine.t
        public net.time4j.engine.l<VietnameseCalendar> apply(VietnameseCalendar vietnameseCalendar) {
            return VietnameseCalendar.A;
        }
    }

    private static class b extends net.time4j.calendar.a<VietnameseCalendar> {
        b() {
            super(VietnameseCalendar.class);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
        @Override // net.time4j.calendar.a, net.time4j.engine.u
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public VietnameseCalendar d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            n aVar;
            int iS = rVar.s(net.time4j.calendar.d.f113148a);
            if (iS == Integer.MIN_VALUE) {
                net.time4j.format.v<g> vVar = VietnameseCalendar.f112993r;
                if (rVar.o(vVar)) {
                    g gVar = (g) rVar.v(vVar);
                    int iS2 = rVar.s(VietnameseCalendar.f112992q);
                    aVar = iS2 != Integer.MIN_VALUE ? gVar.p(iS2) : null;
                }
            } else {
                aVar = new n.a(iS);
            }
            if (aVar == null) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Cannot determine East Asian year.");
                return null;
            }
            net.time4j.format.v<l> vVar2 = VietnameseCalendar.f112995t;
            if (rVar.o(vVar2)) {
                l lVar = (l) rVar.v(vVar2);
                int iS3 = rVar.s(VietnameseCalendar.f112997v);
                if (iS3 != Integer.MIN_VALUE) {
                    return VietnameseCalendar.b1(aVar, lVar, iS3);
                }
            } else {
                int iS4 = rVar.s(VietnameseCalendar.f112998w);
                if (iS4 != Integer.MIN_VALUE && iS4 >= 1) {
                    return (VietnameseCalendar) VietnameseCalendar.b1(aVar, l.f(1), 1).S(iS4 - 1, d.DAYS);
                }
            }
            return null;
        }
    }

    private static class c extends h<VietnameseCalendar> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final List<net.time4j.tz.p> f113004f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f113005g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f113006h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f113007i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f113008j;

        static {
            ArrayList arrayList = new ArrayList(5);
            net.time4j.tz.f fVar = net.time4j.tz.f.AHEAD_OF_UTC;
            arrayList.add(net.time4j.tz.p.f(fVar, 116, 25, 0.0d));
            arrayList.add(net.time4j.tz.p.f(fVar, org.objectweb.asm.w.T1, 35, 0.0d));
            arrayList.add(net.time4j.tz.p.r(fVar, 8, 0));
            arrayList.add(net.time4j.tz.p.r(fVar, 7, 0));
            f113004f = Collections.unmodifiableList(arrayList);
            f113005g = net.time4j.l0.x1(1841, 1, 1).d();
            f113006h = net.time4j.l0.x1(1954, 7, 1).d();
            f113007i = net.time4j.l0.x1(1968, 1, 1).d();
            f113008j = net.time4j.l0.x1(AMapException.f71897r3, 2, 1).d();
        }

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // net.time4j.calendar.h
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public VietnameseCalendar i(int i10, int i11, l lVar, int i12, long j10) {
            return new VietnameseCalendar(i10, i11, lVar, i12, j10);
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Collections.EMPTY_LIST;
        }

        @Override // net.time4j.calendar.h, net.time4j.engine.l
        public long g() {
            return f113008j;
        }

        @Override // net.time4j.calendar.h
        int[] l() {
            return VietnameseCalendar.f112991p;
        }

        @Override // net.time4j.calendar.h
        net.time4j.tz.p n(long j10) {
            return j10 < f113005g ? f113004f.get(0) : j10 < f113006h ? f113004f.get(1) : j10 < f113007i ? f113004f.get(2) : f113004f.get(3);
        }

        @Override // net.time4j.calendar.h
        boolean q(int i10, int i11, l lVar, int i12) {
            if (i10 < 75) {
                return false;
            }
            if (i10 != 75 || i11 >= 10) {
                return super.q(i10, i11, lVar, i12);
            }
            return false;
        }

        c(a aVar) {
        }
    }

    public enum d implements net.time4j.engine.w {
        CYCLES(1.893415507776E9d),
        YEARS(3.15569251296E7d),
        MONTHS(2551442.8775903997d),
        WEEKS(604800.0d),
        DAYS(86400.0d);

        private final transient double length;

        d(double d10) {
            this.length = d10;
        }

        public int a(VietnameseCalendar vietnameseCalendar, VietnameseCalendar vietnameseCalendar2) {
            return (int) vietnameseCalendar.U(vietnameseCalendar2, this);
        }

        @Override // net.time4j.engine.w
        public double getLength() {
            return this.length;
        }

        @Override // net.time4j.engine.w
        public boolean o() {
            return true;
        }
    }

    static {
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("CYCLE", VietnameseCalendar.class, 75, 94, (char) 0, null, null);
        f112992q = jVar;
        i iVar = i.f113307a;
        f112993r = iVar;
        m mVarH = m.H();
        f112994s = mVarH;
        k kVar = k.f113329a;
        f112995t = kVar;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("MONTH_AS_ORDINAL", VietnameseCalendar.class, 1, 12, (char) 0, null, null);
        f112996u = jVar2;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("DAY_OF_MONTH", VietnameseCalendar.class, 1, 30, 'd');
        f112997v = jVar3;
        net.time4j.calendar.service.j jVar4 = new net.time4j.calendar.service.j("DAY_OF_YEAR", VietnameseCalendar.class, 1, 355, 'D');
        f112998w = jVar4;
        net.time4j.calendar.service.k kVar2 = new net.time4j.calendar.service.k(VietnameseCalendar.class, X0());
        f112999x = kVar2;
        r0<VietnameseCalendar> r0Var = new r0<>(VietnameseCalendar.class, jVar3, kVar2);
        f113000y = r0Var;
        f113001z = r0Var;
        c cVar = new c();
        A = cVar;
        j0.c cVarM = j0.c.m(d.class, VietnameseCalendar.class, new b(), cVar);
        cVarM.f(jVar, j.u0(iVar));
        net.time4j.engine.a0 a0VarI0 = j.I0(kVar);
        d dVar = d.YEARS;
        cVarM.g(iVar, a0VarI0, dVar);
        cVarM.f(mVarH, m.H());
        net.time4j.engine.a0 a0VarD0 = j.D0(jVar3);
        d dVar2 = d.MONTHS;
        cVarM.g(kVar, a0VarD0, dVar2);
        cVarM.g(jVar2, j.C0(jVar3), dVar2);
        net.time4j.engine.a0 a0VarV0 = j.v0();
        d dVar3 = d.DAYS;
        cVarM.g(jVar3, a0VarV0, dVar3);
        cVarM.g(jVar4, j.z0(), dVar3);
        cVarM.g(kVar2, new s0(X0(), new a()), dVar3);
        cVarM.f(r0Var, new r0.a(r0Var));
        cVarM.f(net.time4j.calendar.d.f113148a, new l0(cVar, jVar4));
        d dVar4 = d.CYCLES;
        cVarM.j(dVar4, new j.c(0), dVar4.getLength(), Collections.singleton(dVar));
        cVarM.j(dVar, new j.c(1), dVar.getLength(), Collections.singleton(dVar4));
        cVarM.j(dVar2, new j.c(2), dVar2.getLength(), Collections.EMPTY_SET);
        d dVar5 = d.WEEKS;
        cVarM.j(dVar5, new j.c(3), dVar5.getLength(), Collections.singleton(dVar3));
        cVarM.j(dVar3, new j.c(4), dVar3.getLength(), Collections.singleton(dVar5));
        cVarM.h(new d.h(VietnameseCalendar.class, jVar3, jVar4, X0()));
        B = cVarM.c();
    }

    private VietnameseCalendar(int i10, int i11, l lVar, int i12, long j10) {
        super(i10, i11, lVar, i12, j10);
    }

    public static net.time4j.engine.j0<d, VietnameseCalendar> V0() {
        return B;
    }

    public static i1 X0() {
        return i1.k(new Locale("vi", "VN"));
    }

    public static boolean Y0(n nVar, l lVar, int i10) {
        return A.q(nVar.e(), nVar.g().getNumber(), lVar, i10);
    }

    public static VietnameseCalendar Z0() {
        return (VietnameseCalendar) w0.g().f(B);
    }

    static VietnameseCalendar a1(int i10, int i11, l lVar, int i12) {
        return new VietnameseCalendar(i10, i11, lVar, i12, A.y(i10, i11, lVar, i12));
    }

    public static VietnameseCalendar b1(n nVar, l lVar, int i10) {
        return a1(nVar.e(), nVar.g().getNumber(), lVar, i10);
    }

    public static VietnameseCalendar c1(int i10) {
        return b1(new n.a(i10), l.f(1), 1);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    public net.time4j.engine.j0<d, VietnameseCalendar> z() {
        return B;
    }

    protected VietnameseCalendar W0() {
        return this;
    }

    @Override // net.time4j.calendar.j
    h<VietnameseCalendar> s0() {
        return A;
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return B;
    }

    VietnameseCalendar(int i10, int i11, l lVar, int i12, long j10, a aVar) {
        super(i10, i11, lVar, i12, j10);
    }
}