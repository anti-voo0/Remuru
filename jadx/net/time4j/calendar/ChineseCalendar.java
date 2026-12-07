package net.time4j.calendar;

import androidx.media3.common.PlaybackException;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.text.ParsePosition;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import net.time4j.calendar.d;
import net.time4j.calendar.j;
import net.time4j.calendar.n;
import net.time4j.calendar.n0.a;
import net.time4j.calendar.r0;
import net.time4j.engine.ChronoException;
import net.time4j.engine.j0;
import net.time4j.g1;
import net.time4j.i1;
import net.time4j.w0;

/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("chinese")
public final class ChineseCalendar extends j<e, ChineseCalendar> implements net.time4j.format.h {
    private static final r0<ChineseCalendar> A;

    @net.time4j.engine.d0(format = "F")
    public static final g0<ChineseCalendar> B;
    private static final h<ChineseCalendar> C;
    private static final net.time4j.engine.j0<e, ChineseCalendar> D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f112627p = {4281, 5, 4284, 4, 4287, 1, 4289, 6, 4292, 5, 4295, 3, 4297, 8, 4300, 6, 4303, 4, 4306, 2, 4308, 7, 4311, 5, 4314, 3, 4316, 8, 4319, 6, 4322, 4, 4325, 3, 4327, 7, 4330, 5, 4333, 3, 4335, 7, 4338, 6, 4341, 4, 4344, 3, 4346, 7, 4349, 5, 4352, 3, 4354, 8, 4357, 6, 4360, 4, 4363, 2, 4365, 7, 4368, 5, 4371, 4, 4373, 9, 4376, 6, 4379, 4, 4382, 3, 4384, 7, 4387, 5, 4390, 4, 4392, 9, 4395, 6, 4398, 5, 4401, 2, 4403, 7, 4406, 5, 4409, 3, 4411, 10, 4414, 6, 4417, 5, 4420, 3, 4422, 7, 4425, 5, 4428, 4, 4431, 2, 4433, 6, 4436, 4, 4439, 2, 4441, 7, 4444, 5, 4447, 3, 4450, 2, 4452, 6, 4455, 4, 4458, 3, 4460, 7, 4463, 5, 4466, 4, 4468, 9, 4471, 6, 4474, 4, 4477, 3, 4479, 7, 4482, 5, 4485, 4, 4487, 8, 4490, 7, 4493, 5, 4496, 3, 4498, 8, 4501, 5, 4504, 4, 4506, 10, 4509, 6, 4512, 5, 4515, 3, 4517, 7, 4520, 5, 4523, 4, 4526, 2, 4528, 6, 4531, 5, 4534, 3, 4536, 8, 4539, 5, 4542, 4, 4545, 2, 4547, 6, 4550, 5, 4553, 2, 4555, 7, 4558, 5, 4561, 4, 4564, 2, 4566, 6, 4569, 5, 4572, 3, 4574, 7, 4577, 6, 4580, 4, 4583, 2, 4585, 7, 4588, 5, 4591, 3, 4593, 8, 4596, 6, 4599, 4, 4602, 3, 4604, 7, 4607, 5, 4610, 4, 4612, 8, 4615, 6, 4618, 4, 4620, 10, 4623, 6, 4626, 5, 4629, 3, 4631, 8, 4634, 5, 4637, 4, 4640, 2, 4642, 7, 4645, 5, 4648, 4, 4650, 9, 4653, 6, 4656, 4, 4659, 2, 4661, 6, 4664, 5, 4667, 3, 4669, 11, 4672, 6, 4675, 5, 4678, 2, 4680, 7, 4683, 5, 4686, 3, 4688, 8, 4691, 6, 4694, 4, 4697, 3, 4699, 7, 4702, 5, 4705, 4, 4707, 8, 4710, 6, 4713, 4, 4716, 3, 4718, 7, 4721, 5, 4724, 4, 4726, 8, 4729, 6, 4732, 4, 4735, 2, 4737, 7, 4740, 5, 4743, 4, 4745, 9, 4748, 6, 4751, 4, 4754, 3, 4756, 7, 4759, 5, 4762, 4, 4764, 11, 4767, 6, 4770, 5, 4773, 2, 4775, 7, 4778, 5, 4781, 4, 4783, 11, 4786, 6, 4789, 5, 4792, 3, 4794, 7, 4797, 6, 4800, 4, 4802, 10, 4805, 6, 4808, 5, 4811, 3, 4813, 7, 4816, 6, 4819, 4, 4822, 2, 4824, 6, 4827, 5, 4830, 3, 4832, 7, 4835, 6, 4838, 4, 4840, 9, 4843, 6, 4846, 4, 4849, 3, 4851, 7, 4854, 5, 4857, 4, 4859, 9, 4862, 7, 4865, 5, 4868, 3, 4870, 8, 4873, 5, 4876, 4, 4878, 11, 4881, 6, 4884, 5, 4887, 3, 4889, 7, 4892, 6, 4895, 5, 4898, 1, 4900, 7, 4903, 5, 4906, 3, 4908, 8, 4911, 6, 4914, 4, 4917, 2, 4919, 6, 4922, 5, 4925, 3, 4927, 7, 4930, 6, 4933, 4, 4936, 2, 4938, 6, 4941, 5, 4944, 3, 4946, 7, 4949, 6, 4952, 4, 4954, 10, 4957, 7, 4960, 5, 4963, 3, 4965, 8, 4968, 6, 4971, 4, 4974, 3, 4976, 7, 4979, 5, 4982, 4, 4984, 8, 4987, 6, 4990, 5, 4993, 1, 4995, 7, 4998, 5, PlaybackException.f47538p0, 4, PlaybackException.Q1, 8, 5006, 6, 5009, 5, 5012, 2, 5014, 7, 5017, 5, 5020, 4, 5022, 10, 5025, 6, 5028, 4, 5031, 2, 5033, 6, 5036, 5, 5039, 3, 5041, 8, 5044, 6, 5047, 5, 5050, 2, 5052, 7, 5055, 5, 5058, 3, 5060, 8, 5063, 6, 5066, 4, 5069, 3, 5071, 7, 5074, 5, 5077, 4, 5079, 8, 5082, 7, 5085, 5, 5088, 3, 5090, 8, 5093, 5, 5096, 4, 5098, 8, 5101, 6, 5104, 5, 5107, 3, 5109, 7, 5112, 5, 5115, 4, 5117, 10, 5120, 6, 5123, 5, 5126, 3, 5128, 7, 5131, 5, 5134, 4, 5136, 10, 5139, 6, 5142, 5, 5145, 2, 5147, 7, 5150, 5, 5153, 4, 5156, 1, 5158, 6, 5161, 5, 5164, 3, 5166, 7, 5169, 6, 5172, 4, 5175, 1, 5177, 7, 5180, 5, 5183, 3, 5185, 7, 5188, 6, 5191, 4, 5193, 8, 5196, 7, 5199, 5, 5202, 4, 5204, 7, 5207, 6, 5210, 4, 5212, 9, 5215, 7, 5218, 5, 5221, 3, 5223, 7, 5226, 6, 5229, 4, 5231, 10, 5234, 7, 5237, 5, 5240, 3, 5242, 8, 5245, 6, 5248, 4, 5250, 11, 5253, 6, 5256, 5, 5259, 3, 5261, 8, 5264, 6, 5267, 5, 5270, 1, 5272, 7, 5275, 5, 5278, 3, 5280, 8, 5283, 6, 5286, 4, 5289, 2, 5291, 7, 5294, 5, 5297, 3, 5299, 7, 5302, 6, 5305, 4, 5308, 3, 5310, 7, 5313, 5, 5316, 3, 5318, 7, 5321, 6, 5324, 4, 5327, 3, 5329, 7, 5332, 5, 5335, 3, 5337, 8, 5340, 6, 5343, 4, 5346, 2, 5348, 7, 5351, 5, 5354, 4, 5356, 9, 5359, 6, 5362, 5, 5364, 11, 5367, 7, 5370, 5, 5373, 4, 5375, 9, 5378, 6, 5381, 5, 5384, 2, 5386, 7, 5389, 6, 5392, 4, 5394, 8, 5397, 6, 5400, 5, 5403, 3, 5405, 7, 5408, 6, 5411, 4, 5413, 8, 5416, 6, 5419, 5, 5422, 3, 5424, 7, 5427, 6, 5430, 3, 5432, 8, 5435, 6, 5438, 4, 5441, 3, 5443, 7, 5446, 6, 5449, 4, 5451, 9, 5454, 7, 5457, 5, 5460, 3, 5462, 8, 5465, 5, 5468, 4, 5470, 9, 5473, 6, 5476, 5, 5479, 3, 5481, 8, 5484, 6, 5487, 4, 5489, 9, 5492, 6, 5495, 5, 5498, 3, 5500, 7, 5503, 6, 5506, 4, 5508, 10, 5511, 6, 5514, 5, 5517, 3, 5519, 7, 5522, 6, 5525, 4, 5527, 10, 5530, 6, 5533, 5, 5536, 3, 5538, 7, 5541, 6, 5544, 4, 5546, 11, 5549, 7, 5552, 5, 5555, 3, 5557, 8, 5560, 6, 5563, 4, 5565, 9, 5568, 7, 5571, 5, 5574, 4, 5576, 8, 5579, 6, 5582, 4, 5584, 8, 5587, 7, 5590, 5, 5593, 4, 5595, 8, 5598, 6, 5601, 5, 5603, 10, 5606, 7, 5609, 5, 5612, 3, 5614, 8, 5617, 6, 5620, 4, 5622, 10, 5625, 6, 5628, 5, 5631, 3, 5633, 8, 5636, 6
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @net.time4j.engine.d0(format = "G")
    public static final net.time4j.engine.q<net.time4j.calendar.c> f112628q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final net.time4j.engine.q<Integer> f112629r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @net.time4j.engine.d0(format = "y")
    public static final o0<Integer, ChineseCalendar> f112630s;
    private static final long serialVersionUID = 8743381746750717307L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @net.time4j.engine.d0(format = "U")
    public static final net.time4j.format.v<g> f112631t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final net.time4j.engine.q<n0> f112632u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final net.time4j.format.v<l> f112633v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final o0<Integer, ChineseCalendar> f112634w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final o0<Integer, ChineseCalendar> f112635x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final o0<Integer, ChineseCalendar> f112636y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final o0<g1, ChineseCalendar> f112637z;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112638b = 14;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112639a;

        public SPX() {
        }

        private ChineseCalendar a(ObjectInput objectInput) throws IOException {
            byte b10 = objectInput.readByte();
            byte b11 = objectInput.readByte();
            byte b12 = objectInput.readByte();
            boolean z10 = objectInput.readBoolean();
            byte b13 = objectInput.readByte();
            l lVarF = l.f(b12);
            if (z10) {
                lVarF = lVarF.g();
            }
            return ChineseCalendar.a1(b10, b11, lVarF, b13);
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            j jVar = (j) this.f112639a;
            objectOutput.writeByte(jVar.t0());
            objectOutput.writeByte(jVar.J0().getNumber());
            objectOutput.writeByte(jVar.B0().getNumber());
            objectOutput.writeBoolean(jVar.B0().e());
            objectOutput.writeByte(jVar.w());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112639a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readByte() != 14) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112639a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(14);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112639a = obj;
        }
    }

    static class a implements net.time4j.engine.t<ChineseCalendar, net.time4j.engine.l<ChineseCalendar>> {
        a() {
        }

        public net.time4j.engine.l<ChineseCalendar> a(ChineseCalendar chineseCalendar) {
            return ChineseCalendar.C;
        }

        @Override // net.time4j.engine.t
        public net.time4j.engine.l<ChineseCalendar> apply(ChineseCalendar chineseCalendar) {
            return ChineseCalendar.C;
        }
    }

    private static class b extends net.time4j.format.d<net.time4j.calendar.c> implements net.time4j.format.v<net.time4j.calendar.c>, net.time4j.engine.a0<ChineseCalendar, net.time4j.calendar.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final b f112640b = new b();
        private static final long serialVersionUID = -7868534502157983978L;

        private b() {
            super("ERA");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int Z(ChineseCalendar chineseCalendar) {
            return (((chineseCalendar.t0() - 1) * 60) + chineseCalendar.J0().getNumber()) - 2637;
        }

        private Object readResolve() throws ObjectStreamException {
            return f112640b;
        }

        @Override // net.time4j.format.v
        public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
            appendable.append(((net.time4j.calendar.c) pVar.v(this)).b((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), (net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE)));
        }

        @Override // net.time4j.engine.e
        protected boolean K() {
            return true;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(ChineseCalendar chineseCalendar) {
            return ChineseCalendar.f112630s;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(ChineseCalendar chineseCalendar) {
            return ChineseCalendar.f112630s;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.c y0() {
            return net.time4j.calendar.c.YELLOW_EMPEROR;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.c Y0() {
            return net.time4j.calendar.c.QING_SHUNZHI_1644_1662;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.c u(ChineseCalendar chineseCalendar) {
            return net.time4j.calendar.c.YELLOW_EMPEROR;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.c v(ChineseCalendar chineseCalendar) {
            return net.time4j.calendar.c.QING_SHUNZHI_1644_1662;
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.c p(ChineseCalendar chineseCalendar) {
            int iZ = Z(chineseCalendar);
            return iZ < 1662 ? net.time4j.calendar.c.QING_SHUNZHI_1644_1662 : iZ < 1723 ? net.time4j.calendar.c.QING_KANGXI_1662_1723 : iZ < 1736 ? net.time4j.calendar.c.QING_YONGZHENG_1723_1736 : iZ < 1796 ? net.time4j.calendar.c.QING_QIANLONG_1736_1796 : iZ < 1821 ? net.time4j.calendar.c.QING_JIAQING_1796_1821 : iZ < 1851 ? net.time4j.calendar.c.QING_DAOGUANG_1821_1851 : iZ < 1862 ? net.time4j.calendar.c.QING_XIANFENG_1851_1862 : iZ < 1875 ? net.time4j.calendar.c.QING_TONGZHI_1862_1875 : iZ < 1909 ? net.time4j.calendar.c.QING_GUANGXU_1875_1909 : chineseCalendar.d() < -21873 ? net.time4j.calendar.c.QING_XUANTONG_1909_1912 : net.time4j.calendar.c.YELLOW_EMPEROR;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public boolean l(ChineseCalendar chineseCalendar, net.time4j.calendar.c cVar) {
            return p(chineseCalendar) == cVar;
        }

        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.c z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
            boolean zBooleanValue = ((Boolean) dVar.b(net.time4j.format.a.f113527i, Boolean.TRUE)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) dVar.b(net.time4j.format.a.f113528j, Boolean.FALSE)).booleanValue();
            net.time4j.format.x xVar = (net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE);
            int index = parsePosition.getIndex();
            for (net.time4j.calendar.c cVar : net.time4j.calendar.c.values()) {
                String strB = cVar.b(locale, xVar);
                int iMax = Math.max(Math.min(strB.length() + index, charSequence.length()), index);
                if (iMax > index) {
                    String string = charSequence.subSequence(index, iMax).toString();
                    if (zBooleanValue) {
                        strB = strB.toLowerCase(locale);
                        string = string.toLowerCase(locale);
                    }
                    if (strB.equals(string) || (zBooleanValue2 && strB.startsWith(string))) {
                        parsePosition.setIndex(iMax);
                        return cVar;
                    }
                }
            }
            if (!locale.getLanguage().isEmpty() && !locale.getLanguage().equals("zh")) {
                for (net.time4j.calendar.c cVar2 : net.time4j.calendar.c.values()) {
                    Locale locale2 = Locale.ROOT;
                    String strB2 = cVar2.b(locale2, xVar);
                    int iMax2 = Math.max(Math.min(strB2.length() + index, charSequence.length()), index);
                    if (iMax2 > index) {
                        String string2 = charSequence.subSequence(index, iMax2).toString();
                        if (zBooleanValue) {
                            strB2 = strB2.toLowerCase(locale2);
                            string2 = string2.toLowerCase(locale2);
                        }
                        if (strB2.equals(string2) || (zBooleanValue2 && strB2.startsWith(string2))) {
                            parsePosition.setIndex(iMax2);
                            return cVar2;
                        }
                    }
                }
            }
            parsePosition.setErrorIndex(index);
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
        public ChineseCalendar o(ChineseCalendar chineseCalendar, net.time4j.calendar.c cVar, boolean z10) {
            if (l(chineseCalendar, cVar)) {
                return chineseCalendar;
            }
            if (cVar == null) {
                throw new IllegalArgumentException("Missing Chinese era.");
            }
            throw new IllegalArgumentException("Chinese era is read-only.");
        }

        @Override // net.time4j.engine.q
        public Class<net.time4j.calendar.c> getType() {
            return net.time4j.calendar.c.class;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            return 'G';
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }
    }

    private static class c extends net.time4j.calendar.a<ChineseCalendar> {
        c() {
            super(ChineseCalendar.class);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
        @Override // net.time4j.calendar.a, net.time4j.engine.u
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public ChineseCalendar d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            n.a aVar;
            n nVarP;
            int iS;
            int iS2 = rVar.s(net.time4j.calendar.d.f113148a);
            if (iS2 == Integer.MIN_VALUE) {
                net.time4j.format.v<g> vVar = ChineseCalendar.f112631t;
                if (rVar.o(vVar)) {
                    g gVar = (g) rVar.v(vVar);
                    int iS3 = rVar.s(ChineseCalendar.f112629r);
                    if (iS3 == Integer.MIN_VALUE) {
                        net.time4j.engine.q<?> qVar = ChineseCalendar.f112628q;
                        if (rVar.o(qVar)) {
                            net.time4j.calendar.c cVar = (net.time4j.calendar.c) rVar.v(qVar);
                            if (cVar.f()) {
                                nVarP = gVar.q(cVar);
                            }
                        }
                    } else {
                        nVarP = gVar.p(iS3);
                    }
                    if (nVarP == null) {
                        rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Cannot determine East Asian year.");
                        return null;
                    }
                    net.time4j.format.v<l> vVar2 = ChineseCalendar.f112633v;
                    if (rVar.o(vVar2)) {
                        l lVar = (l) rVar.v(vVar2);
                        int iS4 = rVar.s(ChineseCalendar.f112635x);
                        if (iS4 != Integer.MIN_VALUE) {
                            return ChineseCalendar.b1(nVarP, lVar, iS4);
                        }
                    } else {
                        int iS5 = rVar.s(ChineseCalendar.f112636y);
                        if (iS5 != Integer.MIN_VALUE && iS5 >= 1) {
                            return (ChineseCalendar) ChineseCalendar.b1(nVarP, l.f(1), 1).S(iS5 - 1, e.DAYS);
                        }
                    }
                    return null;
                }
                net.time4j.engine.q<?> qVar2 = ChineseCalendar.f112628q;
                if (rVar.o(qVar2) && (iS = rVar.s(ChineseCalendar.f112630s)) != Integer.MIN_VALUE) {
                    aVar = new n.a((((net.time4j.calendar.c) rVar.v(qVar2)).e() + iS) - 1);
                }
                nVarP = null;
                if (nVarP == null) {
                }
            } else {
                aVar = new n.a(iS2);
            }
            nVarP = aVar;
            if (nVarP == null) {
            }
        }
    }

    private static class d extends h<ChineseCalendar> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final net.time4j.tz.p f112641f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final net.time4j.tz.p f112642g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f112643h = -15705;

        static {
            net.time4j.tz.f fVar = net.time4j.tz.f.AHEAD_OF_UTC;
            f112641f = net.time4j.tz.p.f(fVar, 116, 25, 0.0d);
            f112642g = net.time4j.tz.p.r(fVar, 8, 0);
        }

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // net.time4j.calendar.h
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public ChineseCalendar i(int i10, int i11, l lVar, int i12, long j10) {
            return new ChineseCalendar(i10, i11, lVar, i12, j10);
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Arrays.asList(net.time4j.calendar.c.values());
        }

        @Override // net.time4j.calendar.h
        int[] l() {
            return ChineseCalendar.f112627p;
        }

        @Override // net.time4j.calendar.h
        net.time4j.tz.p n(long j10) {
            return j10 < f112643h ? f112641f : f112642g;
        }

        d(a aVar) {
        }
    }

    public enum e implements net.time4j.engine.w {
        CYCLES(1.893415507776E9d),
        YEARS(3.15569251296E7d),
        MONTHS(2551442.8775903997d),
        WEEKS(604800.0d),
        DAYS(86400.0d);

        private final transient double length;

        e(double d10) {
            this.length = d10;
        }

        public int a(ChineseCalendar chineseCalendar, ChineseCalendar chineseCalendar2) {
            return (int) chineseCalendar.U(chineseCalendar2, this);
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

    private static class f implements net.time4j.engine.e0<ChineseCalendar> {
        private f() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(ChineseCalendar chineseCalendar) {
            return ChineseCalendar.f112633v;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(ChineseCalendar chineseCalendar) {
            return ChineseCalendar.f112633v;
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int getInt(ChineseCalendar chineseCalendar) {
            int iZ = b.f112640b.Z(chineseCalendar);
            return iZ < 1662 ? iZ - 1643 : iZ < 1723 ? iZ - 1661 : iZ < 1736 ? iZ - 1722 : iZ < 1796 ? iZ - 1735 : iZ < 1821 ? iZ - 1795 : iZ < 1851 ? iZ - 1820 : iZ < 1862 ? iZ - 1850 : iZ < 1875 ? iZ - 1861 : iZ < 1909 ? iZ - 1874 : chineseCalendar.d() < -21873 ? iZ - 1908 : iZ + 2698;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Integer u(ChineseCalendar chineseCalendar) {
            return Integer.valueOf(((net.time4j.calendar.c) chineseCalendar.v(ChineseCalendar.f112628q)).c());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer v(ChineseCalendar chineseCalendar) {
            return Integer.valueOf(((net.time4j.calendar.c) chineseCalendar.v(ChineseCalendar.f112628q)).d());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer p(ChineseCalendar chineseCalendar) {
            return Integer.valueOf(getInt(chineseCalendar));
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public boolean k(ChineseCalendar chineseCalendar, int i10) {
            net.time4j.calendar.c cVar = (net.time4j.calendar.c) chineseCalendar.v(ChineseCalendar.f112628q);
            return i10 >= cVar.d() && i10 <= cVar.c();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean l(ChineseCalendar chineseCalendar, Integer num) {
            return num != null && k(chineseCalendar, num.intValue());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public ChineseCalendar d(ChineseCalendar chineseCalendar, int i10, boolean z10) {
            if (k(chineseCalendar, i10)) {
                return (ChineseCalendar) chineseCalendar.S(i10 - getInt(chineseCalendar), e.YEARS);
            }
            throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid year of era: ", i10));
        }

        @Override // net.time4j.engine.a0
        public ChineseCalendar o(ChineseCalendar chineseCalendar, Integer num, boolean z10) {
            if (num != null) {
                return d(chineseCalendar, num.intValue(), z10);
            }
            throw new IllegalArgumentException("Missing year of era.");
        }

        f(a aVar) {
        }
    }

    static {
        b bVar = b.f112640b;
        f112628q = bVar;
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("CYCLE", ChineseCalendar.class, 72, 94, (char) 0, null, null);
        f112629r = jVar;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("YEAR_OF_ERA", ChineseCalendar.class, 1, 5636, 'y', null, null);
        f112630s = jVar2;
        i iVar = i.f113307a;
        f112631t = iVar;
        m mVarH = m.H();
        f112632u = mVarH;
        k kVar = k.f113329a;
        f112633v = kVar;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("MONTH_AS_ORDINAL", ChineseCalendar.class, 1, 12, (char) 0, null, null);
        f112634w = jVar3;
        net.time4j.calendar.service.j jVar4 = new net.time4j.calendar.service.j("DAY_OF_MONTH", ChineseCalendar.class, 1, 30, 'd');
        f112635x = jVar4;
        net.time4j.calendar.service.j jVar5 = new net.time4j.calendar.service.j("DAY_OF_YEAR", ChineseCalendar.class, 1, 355, 'D');
        f112636y = jVar5;
        Locale locale = Locale.CHINA;
        net.time4j.calendar.service.k kVar2 = new net.time4j.calendar.service.k(ChineseCalendar.class, i1.k(locale));
        f112637z = kVar2;
        r0<ChineseCalendar> r0Var = new r0<>(ChineseCalendar.class, jVar4, kVar2);
        A = r0Var;
        B = r0Var;
        d dVar = new d();
        C = dVar;
        j0.c cVarM = j0.c.m(e.class, ChineseCalendar.class, new c(), dVar);
        cVarM.f(bVar, bVar);
        cVarM.f(jVar, j.u0(iVar));
        cVarM.f(jVar2, new f());
        net.time4j.engine.a0 a0VarK0 = j.K0(kVar);
        e eVar = e.YEARS;
        cVarM.g(iVar, a0VarK0, eVar);
        cVarM.f(mVarH, m.H());
        net.time4j.engine.a0 a0VarD0 = j.D0(jVar4);
        e eVar2 = e.MONTHS;
        cVarM.g(kVar, a0VarD0, eVar2);
        cVarM.g(jVar3, j.C0(jVar4), eVar2);
        net.time4j.engine.a0 a0VarV0 = j.v0();
        e eVar3 = e.DAYS;
        cVarM.g(jVar4, a0VarV0, eVar3);
        cVarM.g(jVar5, j.z0(), eVar3);
        cVarM.g(kVar2, new s0(i1.k(locale), new a()), eVar3);
        cVarM.f(r0Var, new r0.a(r0Var));
        cVarM.f(net.time4j.calendar.d.f113148a, new l0(dVar, jVar5));
        e eVar4 = e.CYCLES;
        cVarM.j(eVar4, new j.c(0), eVar4.getLength(), Collections.singleton(eVar));
        cVarM.j(eVar, new j.c(1), eVar.getLength(), Collections.singleton(eVar4));
        cVarM.j(eVar2, new j.c(2), eVar2.getLength(), Collections.EMPTY_SET);
        e eVar5 = e.WEEKS;
        cVarM.j(eVar5, new j.c(3), eVar5.getLength(), Collections.singleton(eVar3));
        cVarM.j(eVar3, new j.c(4), eVar3.getLength(), Collections.singleton(eVar5));
        cVarM.h(new d.h(ChineseCalendar.class, jVar4, jVar5, i1.k(locale)));
        D = cVarM.c();
    }

    private ChineseCalendar(int i10, int i11, l lVar, int i12, long j10) {
        super(i10, i11, lVar, i12, j10);
    }

    public static net.time4j.engine.j0<e, ChineseCalendar> V0() {
        return D;
    }

    public static i1 X0() {
        return i1.k(Locale.CHINA);
    }

    public static boolean Y0(n nVar, l lVar, int i10) {
        return C.q(nVar.e(), nVar.g().getNumber(), lVar, i10);
    }

    public static ChineseCalendar Z0() {
        return (ChineseCalendar) w0.g().f(D);
    }

    static ChineseCalendar a1(int i10, int i11, l lVar, int i12) {
        return new ChineseCalendar(i10, i11, lVar, i12, C.y(i10, i11, lVar, i12));
    }

    public static ChineseCalendar b1(n nVar, l lVar, int i10) {
        return a1(nVar.e(), nVar.g().getNumber(), lVar, i10);
    }

    public static ChineseCalendar c1(int i10) {
        return b1(new n.a(i10), l.f(1), 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ChineseCalendar d1(int i10) {
        ChineseCalendar chineseCalendarC1 = c1(i10);
        n0 n0Var = n0.MINOR_03_QINGMING_015;
        n0Var.getClass();
        return (ChineseCalendar) chineseCalendarC1.K(n0Var.new a());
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
    public net.time4j.engine.j0<e, ChineseCalendar> z() {
        return D;
    }

    protected ChineseCalendar W0() {
        return this;
    }

    @Override // net.time4j.calendar.j
    h<ChineseCalendar> s0() {
        return C;
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return D;
    }

    ChineseCalendar(int i10, int i11, l lVar, int i12, long j10, a aVar) {
        super(i10, i11, lVar, i12, j10);
    }
}