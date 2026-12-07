package net.minidev.json.writer;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ArraysMapper.java */
/* JADX INFO: loaded from: classes7.dex */
public class a<T> extends net.minidev.json.writer.j<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static net.minidev.json.writer.j<int[]> f112469c = new h(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static net.minidev.json.writer.j<Integer[]> f112470d = new i(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static net.minidev.json.writer.j<short[]> f112471e = new j(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static net.minidev.json.writer.j<Short[]> f112472f = new k(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static net.minidev.json.writer.j<byte[]> f112473g = new l(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static net.minidev.json.writer.j<Byte[]> f112474h = new m(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static net.minidev.json.writer.j<char[]> f112475i = new n(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static net.minidev.json.writer.j<Character[]> f112476j = new o(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static net.minidev.json.writer.j<long[]> f112477k = new p(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static net.minidev.json.writer.j<Long[]> f112478l = new C1217a(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static net.minidev.json.writer.j<float[]> f112479m = new b(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static net.minidev.json.writer.j<Float[]> f112480n = new c(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static net.minidev.json.writer.j<double[]> f112481o = new d(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static net.minidev.json.writer.j<Double[]> f112482p = new e(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static net.minidev.json.writer.j<boolean[]> f112483q = new f(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static net.minidev.json.writer.j<Boolean[]> f112484r = new g(null);

    /* JADX INFO: renamed from: net.minidev.json.writer.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArraysMapper.java */
    class C1217a extends a<Long[]> {
        C1217a(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Long[] b(Object obj) {
            List list = (List) obj;
            Long[] lArr = new Long[list.size()];
            int i10 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Float) {
                        lArr[i10] = (Long) obj2;
                    } else {
                        lArr[i10] = Long.valueOf(((Number) obj2).longValue());
                    }
                    i10++;
                }
            }
            return lArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class b extends a<float[]> {
        b(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public float[] b(Object obj) {
            List list = (List) obj;
            float[] fArr = new float[list.size()];
            Iterator it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                fArr[i10] = ((Number) it.next()).floatValue();
                i10++;
            }
            return fArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class c extends a<Float[]> {
        c(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Float[] b(Object obj) {
            List list = (List) obj;
            Float[] fArr = new Float[list.size()];
            int i10 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Float) {
                        fArr[i10] = (Float) obj2;
                    } else {
                        fArr[i10] = Float.valueOf(((Number) obj2).floatValue());
                    }
                    i10++;
                }
            }
            return fArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class d extends a<double[]> {
        d(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public double[] b(Object obj) {
            List list = (List) obj;
            double[] dArr = new double[list.size()];
            Iterator it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                dArr[i10] = ((Number) it.next()).doubleValue();
                i10++;
            }
            return dArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class e extends a<Double[]> {
        e(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Double[] b(Object obj) {
            List list = (List) obj;
            Double[] dArr = new Double[list.size()];
            int i10 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Double) {
                        dArr[i10] = (Double) obj2;
                    } else {
                        dArr[i10] = Double.valueOf(((Number) obj2).doubleValue());
                    }
                    i10++;
                }
            }
            return dArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class f extends a<boolean[]> {
        f(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean[] b(Object obj) {
            List list = (List) obj;
            boolean[] zArr = new boolean[list.size()];
            Iterator it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                zArr[i10] = ((Boolean) it.next()).booleanValue();
                i10++;
            }
            return zArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class g extends a<Boolean[]> {
        g(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Boolean[] b(Object obj) {
            List list = (List) obj;
            Boolean[] boolArr = new Boolean[list.size()];
            int i10 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Boolean) {
                        boolArr[i10] = (Boolean) obj2;
                    } else {
                        if (!(obj2 instanceof Number)) {
                            throw new RuntimeException("can not convert " + obj2 + " toBoolean");
                        }
                        boolArr[i10] = Boolean.valueOf(((Number) obj2).intValue() != 0);
                    }
                    i10++;
                }
            }
            return boolArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class h extends a<int[]> {
        h(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int[] b(Object obj) {
            List list = (List) obj;
            int[] iArr = new int[list.size()];
            Iterator it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                iArr[i10] = ((Number) it.next()).intValue();
                i10++;
            }
            return iArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class i extends a<Integer[]> {
        i(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer[] b(Object obj) {
            List list = (List) obj;
            Integer[] numArr = new Integer[list.size()];
            int i10 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Integer) {
                        numArr[i10] = (Integer) obj2;
                    } else {
                        numArr[i10] = Integer.valueOf(((Number) obj2).intValue());
                    }
                    i10++;
                }
            }
            return numArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class j extends a<short[]> {
        j(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public short[] b(Object obj) {
            List list = (List) obj;
            short[] sArr = new short[list.size()];
            Iterator it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                sArr[i10] = ((Number) it.next()).shortValue();
                i10++;
            }
            return sArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class k extends a<Short[]> {
        k(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Short[] b(Object obj) {
            List list = (List) obj;
            Short[] shArr = new Short[list.size()];
            int i10 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Short) {
                        shArr[i10] = (Short) obj2;
                    } else {
                        shArr[i10] = Short.valueOf(((Number) obj2).shortValue());
                    }
                    i10++;
                }
            }
            return shArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class l extends a<byte[]> {
        l(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public byte[] b(Object obj) {
            List list = (List) obj;
            byte[] bArr = new byte[list.size()];
            Iterator it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                bArr[i10] = ((Number) it.next()).byteValue();
                i10++;
            }
            return bArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class m extends a<Byte[]> {
        m(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Byte[] b(Object obj) {
            List list = (List) obj;
            Byte[] bArr = new Byte[list.size()];
            int i10 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Byte) {
                        bArr[i10] = (Byte) obj2;
                    } else {
                        bArr[i10] = Byte.valueOf(((Number) obj2).byteValue());
                    }
                    i10++;
                }
            }
            return bArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class n extends a<char[]> {
        n(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public char[] b(Object obj) {
            List list = (List) obj;
            char[] cArr = new char[list.size()];
            Iterator it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                cArr[i10] = it.next().toString().charAt(0);
                i10++;
            }
            return cArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class o extends a<Character[]> {
        o(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Character[] b(Object obj) {
            List list = (List) obj;
            Character[] chArr = new Character[list.size()];
            int i10 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    chArr[i10] = Character.valueOf(obj2.toString().charAt(0));
                    i10++;
                }
            }
            return chArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class p extends a<long[]> {
        p(net.minidev.json.writer.i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public long[] b(Object obj) {
            List list = (List) obj;
            long[] jArr = new long[list.size()];
            Iterator it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                jArr[i10] = ((Number) it.next()).intValue();
                i10++;
            }
            return jArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    public static class q<T> extends a<T> {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final Class<?> f112485s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        net.minidev.json.writer.j<?> f112486t;

        public q(net.minidev.json.writer.i iVar, Class<T> cls) {
            super(iVar);
            this.f112485s = cls.getComponentType();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object[]] */
        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        public T b(Object obj) {
            List list = (List) obj;
            ?? r02 = (T) ((Object[]) Array.newInstance(this.f112485s, list.size()));
            Iterator it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                r02[i10] = it.next();
                i10++;
            }
            return r02;
        }

        @Override // net.minidev.json.writer.j
        public net.minidev.json.writer.j<?> h(String str) {
            if (this.f112486t == null) {
                this.f112486t = this.f112530a.a(this.f112485s);
            }
            return this.f112486t;
        }

        @Override // net.minidev.json.writer.j
        public net.minidev.json.writer.j<?> i(String str) {
            if (this.f112486t == null) {
                this.f112486t = this.f112530a.a(this.f112485s);
            }
            return this.f112486t;
        }
    }

    public a(net.minidev.json.writer.i iVar) {
        super(iVar);
    }

    @Override // net.minidev.json.writer.j
    public void a(Object obj, Object obj2) {
        ((List) obj).add(obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.minidev.json.writer.j
    public T b(Object obj) {
        return obj;
    }

    @Override // net.minidev.json.writer.j
    public Object c() {
        return new ArrayList();
    }
}