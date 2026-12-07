package com.hivemq.client.internal.shaded.io.netty.handler.ssl;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.buffer.UnpooledByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.internal.tcnative.Buffer;
import com.hivemq.client.internal.shaded.io.netty.internal.tcnative.CertificateCallback;
import com.hivemq.client.internal.shaded.io.netty.internal.tcnative.Library;
import com.hivemq.client.internal.shaded.io.netty.internal.tcnative.SSL;
import com.hivemq.client.internal.shaded.io.netty.internal.tcnative.SSLContext;
import com.hivemq.client.internal.shaded.io.netty.util.CharsetUtil;
import com.hivemq.client.internal.shaded.io.netty.util.ReferenceCountUtil;
import com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted;
import com.hivemq.client.internal.shaded.io.netty.util.internal.EmptyArrays;
import com.hivemq.client.internal.shaded.io.netty.util.internal.NativeLibraryLoader;
import com.hivemq.client.internal.shaded.io.netty.util.internal.PlatformDependent;
import com.hivemq.client.internal.shaded.io.netty.util.internal.SystemPropertyUtil;
import com.hivemq.client.internal.shaded.io.netty.util.internal.logging.InternalLogger;
import com.hivemq.client.internal.shaded.io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.security.cert.CertificateException;
import javax.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes5.dex */
public final class OpenSsl {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final Set<String> AVAILABLE_CIPHER_SUITES;
    private static final Set<String> AVAILABLE_JAVA_CIPHER_SUITES;
    private static final Set<String> AVAILABLE_OPENSSL_CIPHER_SUITES;
    private static final Set<String> CLIENT_DEFAULT_PROTOCOLS;
    static final List<String> DEFAULT_CIPHERS;
    private static final String[] DEFAULT_NAMED_GROUPS;
    static final String[] EXTRA_SUPPORTED_TLS_1_3_CIPHERS;
    static final String EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING;
    private static final boolean IS_BORINGSSL;
    static final boolean JAVAX_CERTIFICATE_CREATION_SUPPORTED;
    static final String[] NAMED_GROUPS;
    private static final Set<String> SERVER_DEFAULT_PROTOCOLS;
    static final Set<String> SUPPORTED_PROTOCOLS_SET;
    private static final boolean SUPPORTS_KEYMANAGER_FACTORY;
    private static final boolean SUPPORTS_OCSP;
    private static final boolean TLSV13_SUPPORTED;
    private static final Throwable UNAVAILABILITY_CAUSE;
    private static final boolean USE_KEYMANAGER_FACTORY;
    private static final InternalLogger logger;
    private static final String CERT = "-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----";
    private static final String KEY = "-----BEGIN PRIVATE KEY-----\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCCBtayYNDrM3NFnkBbwTd6gaWp\na84ENvkWzWgFGtVAe5iZUChqrAPNdgnQs7Brb3cCBYRDWOlxtnaGmhhDOoRkFMucWEyuFEWUfops\nk0PxjfeRn+JJUEEO4Zt1JslKGUz7hbBD0gCyjgxni9bdLWK/l8YakuBu1dGYF/9FTyiY3QaKOW9a\nUtYdaKMs3zFC3JIW4FDuyxbxFwoBqvLelSbpRRAH4KjqWd+2LRPNqDw+COEAmrZnfBuwZGc/ZhK9\nihorqrOYddFiWn8/GuMEBkCaQsmzhhOb9cUX5+R5jHiL3OodvKid7nJ6tGJuwdpdlYudQv6sWh4x\n0q+vRVLewaaFAgMBAAECggEAP8tPJvFtTxhNJAkCloHz0D0vpDHqQBMgntlkgayqmBqLwhyb18pR\ni0qwgh7HHc7wWqOOQuSqlEnrWRrdcI6TSe8R/sErzfTQNoznKWIPYcI/hskk4sdnQ//Yn9/Jvnsv\nU/BBjOTJxtD+sQbhAl80JcA3R+5sArURQkfzzHOL/YMqzAsn5hTzp7HZCxUqBk3KaHRxV7NefeOE\nxlZuWSmxYWfbFIs4kx19/1t7h8CHQWezw+G60G2VBtSBBxDnhBWvqG6R/wpzJ3nEhPLLY9T+XIHe\nipzdMOOOUZorfIg7M+pyYPji+ZIZxIpY5OjrOzXHciAjRtr5Y7l99K1CG1LguQKBgQDrQfIMxxtZ\nvxU/1cRmUV9l7pt5bjV5R6byXq178LxPKVYNjdZ840Q0/OpZEVqaT1xKVi35ohP1QfNjxPLlHD+K\niDAR9z6zkwjIrbwPCnb5kuXy4lpwPcmmmkva25fI7qlpHtbcuQdoBdCfr/KkKaUCMPyY89LCXgEw\n5KTDj64UywKBgQCNfbO+eZLGzhiHhtNJurresCsIGWlInv322gL8CSfBMYl6eNfUTZvUDdFhPISL\nUljKWzXDrjw0ujFSPR0XhUGtiq89H+HUTuPPYv25gVXO+HTgBFZEPl4PpA+BUsSVZy0NddneyqLk\n42Wey9omY9Q8WsdNQS5cbUvy0uG6WFoX7wKBgQDZ1jpW8pa0x2bZsQsm4vo+3G5CRnZlUp+XlWt2\ndDcp5dC0xD1zbs1dc0NcLeGDOTDv9FSl7hok42iHXXq8AygjEm/QcuwwQ1nC2HxmQP5holAiUs4D\nWHM8PWs3wFYPzE459EBoKTxeaeP/uWAn+he8q7d5uWvSZlEcANs/6e77eQKBgD21Ar0hfFfj7mK8\n9E0FeRZBsqK3omkfnhcYgZC11Xa2SgT1yvs2Va2n0RcdM5kncr3eBZav2GYOhhAdwyBM55XuE/sO\neokDVutNeuZ6d5fqV96TRaRBpvgfTvvRwxZ9hvKF4Vz+9wfn/JvCwANaKmegF6ejs7pvmF3whq2k\ndrZVAoGAX5YxQ5XMTD0QbMAl7/6qp6S58xNoVdfCkmkj1ZLKaHKIjS/benkKGlySVQVPexPfnkZx\np/Vv9yyphBoudiTBS9Uog66ueLYZqpgxlM/6OhYg86Gm3U2ycvMxYjBM1NFiyze21AqAhI+HX+Ot\nmraV2/guSgDgZAhukRZzeQ2RucI=\n-----END PRIVATE KEY-----";

    /* JADX WARN: Can't wrap try/catch for region: R(58:(74:287|42|(4:45|(3:309|47|312)(1:311)|310|43)|308|50|(1:52)(2:53|54)|55|252|57|58|271|59|60|(5:62|260|63|(1:298)(2:67|(1:299)(1:(2:70|(2:72|300)(2:75|296))(0)))|76)|295|77|(1:79)|264|80|277|81|281|82|285|83|84|291|85|86|289|87|283|88|254|89|(38:91|(2:274|93)|248|103|104|132|(1:134)|137|(1:139)|140|(1:142)|143|(1:145)|146|(5:148|(4:150|(1:152)(1:154)|153|155)|301|156|(2:265|158)(3:162|(1:164)(1:165)|166))|167|168|204|(4:207|(3:304|209|307)(3:302|210|306)|305|205)|303|211|(1:213)|214|(1:216)|217|(1:219)|220|(1:222)|223|(1:225)|(1:230)(1:229)|231|(1:233)|244|234|235|237|313)(39:96|(2:267|98)|101|248|103|104|132|(0)|137|(0)|140|(0)|143|(0)|146|(0)|167|168|204|(1:205)|303|211|(0)|214|(0)|217|(0)|220|(0)|223|(0)|(2:227|230)(0)|231|(0)|244|234|235|237|313)|279|102|248|103|104|132|(0)|137|(0)|140|(0)|143|(0)|146|(0)|167|168|204|(1:205)|303|211|(0)|214|(0)|217|(0)|220|(0)|223|(0)|(0)(0)|231|(0)|244|234|235|237|313)|264|80|277|81|281|82|285|83|84|291|85|86|289|87|283|88|254|89|(0)(0)|279|102|248|103|104|132|(0)|137|(0)|140|(0)|143|(0)|146|(0)|167|168|204|(1:205)|303|211|(0)|214|(0)|217|(0)|220|(0)|223|(0)|(0)(0)|231|(0)|244|234|235|237|313) */
    /* JADX WARN: Can't wrap try/catch for region: R(79:27|(2:30|28)|293|31|(4:33|(1:35)|294|36)(1:37)|38|256|39|258|40|(74:287|42|(4:45|(3:309|47|312)(1:311)|310|43)|308|50|(1:52)(2:53|54)|55|252|57|58|271|59|60|(5:62|260|63|(1:298)(2:67|(1:299)(1:(2:70|(2:72|300)(2:75|296))(0)))|76)|295|77|(1:79)|264|80|277|81|281|82|285|83|84|291|85|86|289|87|283|88|254|89|(38:91|(2:274|93)|248|103|104|132|(1:134)|137|(1:139)|140|(1:142)|143|(1:145)|146|(5:148|(4:150|(1:152)(1:154)|153|155)|301|156|(2:265|158)(3:162|(1:164)(1:165)|166))|167|168|204|(4:207|(3:304|209|307)(3:302|210|306)|305|205)|303|211|(1:213)|214|(1:216)|217|(1:219)|220|(1:222)|223|(1:225)|(1:230)(1:229)|231|(1:233)|244|234|235|237|313)(39:96|(2:267|98)|101|248|103|104|132|(0)|137|(0)|140|(0)|143|(0)|146|(0)|167|168|204|(1:205)|303|211|(0)|214|(0)|217|(0)|220|(0)|223|(0)|(2:227|230)(0)|231|(0)|244|234|235|237|313)|279|102|248|103|104|132|(0)|137|(0)|140|(0)|143|(0)|146|(0)|167|168|204|(1:205)|303|211|(0)|214|(0)|217|(0)|220|(0)|223|(0)|(0)(0)|231|(0)|244|234|235|237|313)|56|252|57|58|271|59|60|(0)|295|77|(0)|264|80|277|81|281|82|285|83|84|291|85|86|289|87|283|88|254|89|(0)(0)|279|102|248|103|104|132|(0)|137|(0)|140|(0)|143|(0)|146|(0)|167|168|204|(1:205)|303|211|(0)|214|(0)|217|(0)|220|(0)|223|(0)|(0)(0)|231|(0)|244|234|235|237|313) */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x022d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0232, code lost:
    
        r1 = true;
        r2 = r2;
        r5 = r5;
        r14 = r14;
        r16 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0235, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x023c, code lost:
    
        r1 = r20 ? 1 : 0;
        r2 = r1 ? 1 : 0;
        r5 = r5;
        r14 = r14;
        r16 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0240, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0244, code lost:
    
        r16 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0247, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x024d, code lost:
    
        r5 = 0;
        r16 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0252, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0253, code lost:
    
        r24 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0256, code lost:
    
        r24 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0259, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x025a, code lost:
    
        r24 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0262, code lost:
    
        r24 = r5;
        r5 = 0;
        r14 = 0;
        r16 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x026a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x026b, code lost:
    
        r24 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0275, code lost:
    
        r24 = r5;
        r5 = 0;
        r14 = 0;
        r16 = 0;
        r21 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0281, code lost:
    
        r25 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0283, code lost:
    
        com.hivemq.client.internal.shaded.io.netty.handler.ssl.OpenSsl.logger.debug("KeyManagerFactory not supported.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0288, code lost:
    
        r24.release();
        r2 = r2;
        r5 = r5;
        r14 = r14;
        r16 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0356, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0358, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x035b, code lost:
    
        r24.release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x035e, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0208, code lost:
    
        r2 = r20 ? 1 : 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0292 A[Catch: all -> 0x0296, TryCatch #28 {all -> 0x0296, blocks: (B:182:0x0364, B:184:0x036b, B:187:0x0372, B:190:0x0379, B:193:0x0380, B:194:0x0383, B:132:0x028b, B:134:0x0292, B:139:0x029d, B:142:0x02a4, B:145:0x02ab, B:146:0x02ae, B:148:0x02b7, B:150:0x02d3, B:152:0x02e5, B:155:0x02f2, B:154:0x02ee, B:156:0x02f7, B:162:0x0319, B:164:0x0327, B:166:0x0346, B:165:0x0333), top: B:271:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x029d A[Catch: all -> 0x0296, TryCatch #28 {all -> 0x0296, blocks: (B:182:0x0364, B:184:0x036b, B:187:0x0372, B:190:0x0379, B:193:0x0380, B:194:0x0383, B:132:0x028b, B:134:0x0292, B:139:0x029d, B:142:0x02a4, B:145:0x02ab, B:146:0x02ae, B:148:0x02b7, B:150:0x02d3, B:152:0x02e5, B:155:0x02f2, B:154:0x02ee, B:156:0x02f7, B:162:0x0319, B:164:0x0327, B:166:0x0346, B:165:0x0333), top: B:271:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02a4 A[Catch: all -> 0x0296, TryCatch #28 {all -> 0x0296, blocks: (B:182:0x0364, B:184:0x036b, B:187:0x0372, B:190:0x0379, B:193:0x0380, B:194:0x0383, B:132:0x028b, B:134:0x0292, B:139:0x029d, B:142:0x02a4, B:145:0x02ab, B:146:0x02ae, B:148:0x02b7, B:150:0x02d3, B:152:0x02e5, B:155:0x02f2, B:154:0x02ee, B:156:0x02f7, B:162:0x0319, B:164:0x0327, B:166:0x0346, B:165:0x0333), top: B:271:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02ab A[Catch: all -> 0x0296, TryCatch #28 {all -> 0x0296, blocks: (B:182:0x0364, B:184:0x036b, B:187:0x0372, B:190:0x0379, B:193:0x0380, B:194:0x0383, B:132:0x028b, B:134:0x0292, B:139:0x029d, B:142:0x02a4, B:145:0x02ab, B:146:0x02ae, B:148:0x02b7, B:150:0x02d3, B:152:0x02e5, B:155:0x02f2, B:154:0x02ee, B:156:0x02f7, B:162:0x0319, B:164:0x0327, B:166:0x0346, B:165:0x0333), top: B:271:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02b7 A[Catch: all -> 0x0296, TryCatch #28 {all -> 0x0296, blocks: (B:182:0x0364, B:184:0x036b, B:187:0x0372, B:190:0x0379, B:193:0x0380, B:194:0x0383, B:132:0x028b, B:134:0x0292, B:139:0x029d, B:142:0x02a4, B:145:0x02ab, B:146:0x02ae, B:148:0x02b7, B:150:0x02d3, B:152:0x02e5, B:155:0x02f2, B:154:0x02ee, B:156:0x02f7, B:162:0x0319, B:164:0x0327, B:166:0x0346, B:165:0x0333), top: B:271:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x036b A[Catch: all -> 0x0296, TryCatch #28 {all -> 0x0296, blocks: (B:182:0x0364, B:184:0x036b, B:187:0x0372, B:190:0x0379, B:193:0x0380, B:194:0x0383, B:132:0x028b, B:134:0x0292, B:139:0x029d, B:142:0x02a4, B:145:0x02ab, B:146:0x02ae, B:148:0x02b7, B:150:0x02d3, B:152:0x02e5, B:155:0x02f2, B:154:0x02ee, B:156:0x02f7, B:162:0x0319, B:164:0x0327, B:166:0x0346, B:165:0x0333), top: B:271:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0372 A[Catch: all -> 0x0296, TryCatch #28 {all -> 0x0296, blocks: (B:182:0x0364, B:184:0x036b, B:187:0x0372, B:190:0x0379, B:193:0x0380, B:194:0x0383, B:132:0x028b, B:134:0x0292, B:139:0x029d, B:142:0x02a4, B:145:0x02ab, B:146:0x02ae, B:148:0x02b7, B:150:0x02d3, B:152:0x02e5, B:155:0x02f2, B:154:0x02ee, B:156:0x02f7, B:162:0x0319, B:164:0x0327, B:166:0x0346, B:165:0x0333), top: B:271:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0379 A[Catch: all -> 0x0296, TryCatch #28 {all -> 0x0296, blocks: (B:182:0x0364, B:184:0x036b, B:187:0x0372, B:190:0x0379, B:193:0x0380, B:194:0x0383, B:132:0x028b, B:134:0x0292, B:139:0x029d, B:142:0x02a4, B:145:0x02ab, B:146:0x02ae, B:148:0x02b7, B:150:0x02d3, B:152:0x02e5, B:155:0x02f2, B:154:0x02ee, B:156:0x02f7, B:162:0x0319, B:164:0x0327, B:166:0x0346, B:165:0x0333), top: B:271:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0380 A[Catch: all -> 0x0296, TryCatch #28 {all -> 0x0296, blocks: (B:182:0x0364, B:184:0x036b, B:187:0x0372, B:190:0x0379, B:193:0x0380, B:194:0x0383, B:132:0x028b, B:134:0x0292, B:139:0x029d, B:142:0x02a4, B:145:0x02ab, B:146:0x02ae, B:148:0x02b7, B:150:0x02d3, B:152:0x02e5, B:155:0x02f2, B:154:0x02ee, B:156:0x02f7, B:162:0x0319, B:164:0x0327, B:166:0x0346, B:165:0x0333), top: B:271:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019e A[Catch: all -> 0x0190, PHI: r16
      0x019e: PHI (r16v19 ??) = (r16v21 ??), (r16v22 ??) binds: [B:69:0x0187, B:71:0x018d] A[DONT_GENERATE, DONT_INLINE], TryCatch #20 {all -> 0x0190, blocks: (B:63:0x0177, B:65:0x017b, B:67:0x0181, B:70:0x0189, B:75:0x019e, B:76:0x01a1, B:77:0x01a5, B:79:0x01ab, B:80:0x01bd), top: B:260:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ab A[Catch: all -> 0x0190, TryCatch #20 {all -> 0x0190, blocks: (B:63:0x0177, B:65:0x017b, B:67:0x0181, B:70:0x0189, B:75:0x019e, B:76:0x01a1, B:77:0x01a5, B:79:0x01ab, B:80:0x01bd), top: B:260:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f8 A[Catch: all -> 0x0208, TRY_LEAVE, TryCatch #15 {all -> 0x0208, blocks: (B:89:0x01f2, B:91:0x01f8), top: B:254:0x01f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x020b  */
    /* JADX WARN: Type inference failed for: r14v0, types: [long] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15, types: [long] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [long] */
    /* JADX WARN: Type inference failed for: r16v0, types: [long] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15, types: [long] */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r16v25 */
    /* JADX WARN: Type inference failed for: r16v26 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7, types: [long] */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r5v10, types: [long] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [long] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31, types: [long] */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    static {
        Object obj;
        boolean z10;
        boolean z11;
        ?? r32;
        ?? r22;
        boolean z12;
        InternalLogger internalLogger;
        boolean z13;
        long jMake;
        boolean z14;
        boolean z15;
        long jNewSSL;
        boolean z16;
        long bio;
        ?? privateKey;
        ?? x509Chain;
        ?? bio2;
        int length;
        int i10;
        boolean z17;
        ?? r16;
        ?? r14;
        ?? r52;
        String str;
        boolean z18;
        boolean z19;
        String str2 = "com.hivemq.client.internal.shaded.io.netty.handler.ssl.openssl.useKeyManagerFactory";
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) OpenSsl.class);
        logger = internalLoggerFactory;
        DEFAULT_NAMED_GROUPS = new String[]{"x25519", "secp256r1", "secp384r1", "secp521r1"};
        boolean z20 = false;
        if (SystemPropertyUtil.getBoolean("com.hivemq.client.internal.shaded.io.netty.handler.ssl.noOpenSsl", false)) {
            th = new UnsupportedOperationException("OpenSSL was explicit disabled with -Dio.netty.handler.ssl.noOpenSsl=true");
            internalLoggerFactory.debug("netty-tcnative explicit disabled; OpenSslEngine will be unavailable.", th);
        } else {
            try {
                Class.forName("com.hivemq.client.internal.shaded.io.netty.internal.tcnative.SSLContext", false, PlatformDependent.getClassLoader(OpenSsl.class));
                th = null;
            } catch (ClassNotFoundException e10) {
                th = e10;
                logger.debug("netty-tcnative not in the classpath; OpenSslEngine will be unavailable.");
            }
            if (th == null) {
                try {
                    loadTcNative();
                } catch (Throwable th) {
                    th = th;
                    logger.debug("Failed to load netty-tcnative; OpenSslEngine will be unavailable, unless the application has already loaded the symbols by some other means. See https://netty.io/wiki/forked-tomcat-native.html for more information.", th);
                }
                Throwable th2 = th;
                try {
                    String str3 = SystemPropertyUtil.get("com.hivemq.client.internal.shaded.io.netty.handler.ssl.openssl.engine", null);
                    if (str3 == null) {
                        logger.debug("Initialize netty-tcnative using engine: 'default'");
                    } else {
                        logger.debug("Initialize netty-tcnative using engine: '{}'", str3);
                    }
                    initializeTcNative(str3);
                    th = null;
                } catch (Throwable th3) {
                    if (th2 == null) {
                        th2 = th3;
                    }
                    logger.debug("Failed to initialize netty-tcnative; OpenSslEngine will be unavailable. See https://netty.io/wiki/forked-tomcat-native.html for more information.", th3);
                    th = th2;
                }
            }
        }
        UNAVAILABILITY_CAUSE = th;
        CLIENT_DEFAULT_PROTOCOLS = protocols("jdk.tls.client.protocols");
        SERVER_DEFAULT_PROTOCOLS = protocols("jdk.tls.server.protocols");
        String str4 = "";
        if (th != null) {
            DEFAULT_CIPHERS = Collections.EMPTY_LIST;
            Set<String> set = Collections.EMPTY_SET;
            AVAILABLE_OPENSSL_CIPHER_SUITES = set;
            AVAILABLE_JAVA_CIPHER_SUITES = set;
            AVAILABLE_CIPHER_SUITES = set;
            SUPPORTS_KEYMANAGER_FACTORY = false;
            USE_KEYMANAGER_FACTORY = false;
            SUPPORTED_PROTOCOLS_SET = set;
            SUPPORTS_OCSP = false;
            TLSV13_SUPPORTED = false;
            IS_BORINGSSL = false;
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS = EmptyArrays.EMPTY_STRINGS;
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING = "";
            NAMED_GROUPS = DEFAULT_NAMED_GROUPS;
            JAVAX_CERTIFICATE_CREATION_SUPPORTED = false;
            return;
        }
        logger.debug("netty-tcnative using native library: {}", SSL.versionString());
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet(128);
        String[] strArr = DEFAULT_NAMED_GROUPS;
        String[] strArr2 = new String[strArr.length];
        for (int i11 = 0; i11 < strArr.length; i11++) {
            strArr2[i11] = GroupsConverter.toOpenSsl(strArr[i11]);
        }
        boolean zEquals = "BoringSSL".equals(versionString());
        IS_BORINGSSL = zEquals;
        if (zEquals) {
            String[] strArr3 = {"TLS_AES_128_GCM_SHA256", "TLS_AES_256_GCM_SHA384", "TLS_CHACHA20_POLY1305_SHA256"};
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS = strArr3;
            StringBuilder sb2 = new StringBuilder(128);
            for (String str5 : strArr3) {
                sb2.append(str5);
                sb2.append(":");
            }
            sb2.setLength(sb2.length() - 1);
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING = sb2.toString();
            obj = strArr3;
        } else {
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS = EmptyArrays.EMPTY_STRINGS;
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING = "";
            obj = str4;
        }
        try {
            try {
                try {
                    jMake = SSLContext.make(63, 1);
                    try {
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Exception e11) {
                    e = e11;
                    z10 = false;
                    str2 = null;
                    obj = null;
                    z11 = false;
                    logger.warn("Failed to get the list of available OpenSSL cipher suites.", (Throwable) e);
                    r22 = str2;
                    r32 = obj;
                    NAMED_GROUPS = strArr;
                    Set<String> setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
                    AVAILABLE_OPENSSL_CIPHER_SUITES = setUnmodifiableSet;
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet(setUnmodifiableSet.size() * 2);
                    while (r0.hasNext()) {
                    }
                    SslUtils.addIfSupported(linkedHashSet2, arrayList, SslUtils.DEFAULT_CIPHER_SUITES);
                    SslUtils.addIfSupported(linkedHashSet2, arrayList, SslUtils.TLSV13_CIPHER_SUITES);
                    SslUtils.addIfSupported(linkedHashSet2, arrayList, EXTRA_SUPPORTED_TLS_1_3_CIPHERS);
                    SslUtils.useFallbackCiphersIfDefaultIsEmpty(arrayList, linkedHashSet2);
                    List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
                    DEFAULT_CIPHERS = listUnmodifiableList;
                    Set<String> setUnmodifiableSet2 = Collections.unmodifiableSet(linkedHashSet2);
                    AVAILABLE_JAVA_CIPHER_SUITES = setUnmodifiableSet2;
                    Set<String> set2 = AVAILABLE_OPENSSL_CIPHER_SUITES;
                    LinkedHashSet linkedHashSet3 = new LinkedHashSet(setUnmodifiableSet2.size() + set2.size());
                    linkedHashSet3.addAll(set2);
                    linkedHashSet3.addAll(setUnmodifiableSet2);
                    AVAILABLE_CIPHER_SUITES = linkedHashSet3;
                    SUPPORTS_KEYMANAGER_FACTORY = z11;
                    USE_KEYMANAGER_FACTORY = r22;
                    LinkedHashSet linkedHashSet4 = new LinkedHashSet(6);
                    linkedHashSet4.add("SSLv2Hello");
                    if (doesSupportProtocol(1, SSL.SSL_OP_NO_SSLv2)) {
                    }
                    if (doesSupportProtocol(2, SSL.SSL_OP_NO_SSLv3)) {
                    }
                    if (doesSupportProtocol(4, SSL.SSL_OP_NO_TLSv1)) {
                    }
                    if (doesSupportProtocol(8, SSL.SSL_OP_NO_TLSv1_1)) {
                    }
                    if (doesSupportProtocol(16, SSL.SSL_OP_NO_TLSv1_2)) {
                    }
                    if (r32 == 0) {
                    }
                    Set<String> setUnmodifiableSet3 = Collections.unmodifiableSet(linkedHashSet4);
                    SUPPORTED_PROTOCOLS_SET = setUnmodifiableSet3;
                    SUPPORTS_OCSP = doesSupportOcsp();
                    internalLogger = logger;
                    if (internalLogger.isDebugEnabled()) {
                    }
                    try {
                        X509Certificate.getInstance("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII));
                        z13 = z12;
                    } catch (CertificateException unused) {
                        z13 = z10;
                    }
                    JAVAX_CERTIFICATE_CREATION_SUPPORTED = z13;
                    return;
                }
            } catch (Exception e12) {
                e = e12;
                logger.warn("Failed to get the list of available OpenSSL cipher suites.", (Throwable) e);
                r22 = str2;
                r32 = obj;
                NAMED_GROUPS = strArr;
                Set<String> setUnmodifiableSet4 = Collections.unmodifiableSet(linkedHashSet);
                AVAILABLE_OPENSSL_CIPHER_SUITES = setUnmodifiableSet4;
                LinkedHashSet linkedHashSet22 = new LinkedHashSet(setUnmodifiableSet4.size() * 2);
                while (r0.hasNext()) {
                }
                SslUtils.addIfSupported(linkedHashSet22, arrayList, SslUtils.DEFAULT_CIPHER_SUITES);
                SslUtils.addIfSupported(linkedHashSet22, arrayList, SslUtils.TLSV13_CIPHER_SUITES);
                SslUtils.addIfSupported(linkedHashSet22, arrayList, EXTRA_SUPPORTED_TLS_1_3_CIPHERS);
                SslUtils.useFallbackCiphersIfDefaultIsEmpty(arrayList, linkedHashSet22);
                List<String> listUnmodifiableList2 = Collections.unmodifiableList(arrayList);
                DEFAULT_CIPHERS = listUnmodifiableList2;
                Set<String> setUnmodifiableSet22 = Collections.unmodifiableSet(linkedHashSet22);
                AVAILABLE_JAVA_CIPHER_SUITES = setUnmodifiableSet22;
                Set<String> set22 = AVAILABLE_OPENSSL_CIPHER_SUITES;
                LinkedHashSet linkedHashSet32 = new LinkedHashSet(setUnmodifiableSet22.size() + set22.size());
                linkedHashSet32.addAll(set22);
                linkedHashSet32.addAll(setUnmodifiableSet22);
                AVAILABLE_CIPHER_SUITES = linkedHashSet32;
                SUPPORTS_KEYMANAGER_FACTORY = z11;
                USE_KEYMANAGER_FACTORY = r22;
                LinkedHashSet linkedHashSet42 = new LinkedHashSet(6);
                linkedHashSet42.add("SSLv2Hello");
                if (doesSupportProtocol(1, SSL.SSL_OP_NO_SSLv2)) {
                }
                if (doesSupportProtocol(2, SSL.SSL_OP_NO_SSLv3)) {
                }
                if (doesSupportProtocol(4, SSL.SSL_OP_NO_TLSv1)) {
                }
                if (doesSupportProtocol(8, SSL.SSL_OP_NO_TLSv1_1)) {
                }
                if (doesSupportProtocol(16, SSL.SSL_OP_NO_TLSv1_2)) {
                }
                if (r32 == 0) {
                }
                Set<String> setUnmodifiableSet32 = Collections.unmodifiableSet(linkedHashSet42);
                SUPPORTED_PROTOCOLS_SET = setUnmodifiableSet32;
                SUPPORTS_OCSP = doesSupportOcsp();
                internalLogger = logger;
                if (internalLogger.isDebugEnabled()) {
                }
                X509Certificate.getInstance("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII));
                z13 = z12;
                JAVAX_CERTIFICATE_CREATION_SUPPORTED = z13;
                return;
            }
            try {
                try {
                    try {
                        try {
                            if (SslProvider.isTlsv13Supported(SslProvider.JDK)) {
                                try {
                                    StringBuilder sb3 = new StringBuilder();
                                    Iterator<String> it = SslUtils.TLSV13_CIPHERS.iterator();
                                    while (it.hasNext()) {
                                        String openSsl = CipherSuiteConverter.toOpenSsl(it.next(), IS_BORINGSSL);
                                        if (openSsl != null) {
                                            sb3.append(openSsl);
                                            sb3.append(':');
                                        }
                                    }
                                    if (sb3.length() == 0) {
                                        z14 = false;
                                    } else {
                                        sb3.setLength(sb3.length() - 1);
                                        SSLContext.setCipherSuite(jMake, sb3.toString(), true);
                                        z14 = true;
                                    }
                                    z15 = z14;
                                } catch (Exception unused2) {
                                    z15 = false;
                                } catch (Throwable th5) {
                                    th = th5;
                                    SSLContext.free(jMake);
                                    throw th;
                                }
                                SSLContext.setCipherSuite(jMake, "ALL", false);
                                jNewSSL = SSL.newSSL(jMake, true);
                                String[] ciphers = SSL.getCiphers(jNewSSL);
                                length = ciphers.length;
                                i10 = 0;
                                while (i10 < length) {
                                    z16 = z20;
                                    try {
                                        String str6 = ciphers[i10];
                                        if (str6 != null && (privateKey = str6.isEmpty()) == 0) {
                                            privateKey = linkedHashSet.contains(str6);
                                            privateKey = privateKey;
                                            if (privateKey == 0) {
                                                if (!z15) {
                                                    privateKey = SslUtils.isTLSv13Cipher(str6);
                                                    privateKey = privateKey;
                                                    if (privateKey == 0) {
                                                        linkedHashSet.add(str6);
                                                    }
                                                }
                                            }
                                        }
                                        i10++;
                                        z20 = z16 ? 1 : 0;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        bio2 = 0;
                                        x509Chain = 0;
                                        privateKey = 0;
                                        bio = 0;
                                        SSL.freeSSL(jNewSSL);
                                        if (bio != 0) {
                                        }
                                        if (bio2 != 0) {
                                        }
                                        if (x509Chain != 0) {
                                        }
                                        if (privateKey != 0) {
                                        }
                                        throw th;
                                    }
                                }
                                z16 = z20;
                                z17 = IS_BORINGSSL;
                                bio2 = z20;
                                x509Chain = length;
                                if (z17) {
                                    Collections.addAll(linkedHashSet, EXTRA_SUPPORTED_TLS_1_3_CIPHERS);
                                    String[] strArr4 = {"AEAD-AES128-GCM-SHA256", "AEAD-AES256-GCM-SHA384", "AEAD-CHACHA20-POLY1305-SHA256"};
                                    Collections.addAll(linkedHashSet, strArr4);
                                    bio2 = strArr4;
                                    x509Chain = "AEAD-AES256-GCM-SHA384";
                                }
                                PemPrivateKey pemPrivateKeyValueOf = PemPrivateKey.valueOf("-----BEGIN PRIVATE KEY-----\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCCBtayYNDrM3NFnkBbwTd6gaWp\na84ENvkWzWgFGtVAe5iZUChqrAPNdgnQs7Brb3cCBYRDWOlxtnaGmhhDOoRkFMucWEyuFEWUfops\nk0PxjfeRn+JJUEEO4Zt1JslKGUz7hbBD0gCyjgxni9bdLWK/l8YakuBu1dGYF/9FTyiY3QaKOW9a\nUtYdaKMs3zFC3JIW4FDuyxbxFwoBqvLelSbpRRAH4KjqWd+2LRPNqDw+COEAmrZnfBuwZGc/ZhK9\nihorqrOYddFiWn8/GuMEBkCaQsmzhhOb9cUX5+R5jHiL3OodvKid7nJ6tGJuwdpdlYudQv6sWh4x\n0q+vRVLewaaFAgMBAAECggEAP8tPJvFtTxhNJAkCloHz0D0vpDHqQBMgntlkgayqmBqLwhyb18pR\ni0qwgh7HHc7wWqOOQuSqlEnrWRrdcI6TSe8R/sErzfTQNoznKWIPYcI/hskk4sdnQ//Yn9/Jvnsv\nU/BBjOTJxtD+sQbhAl80JcA3R+5sArURQkfzzHOL/YMqzAsn5hTzp7HZCxUqBk3KaHRxV7NefeOE\nxlZuWSmxYWfbFIs4kx19/1t7h8CHQWezw+G60G2VBtSBBxDnhBWvqG6R/wpzJ3nEhPLLY9T+XIHe\nipzdMOOOUZorfIg7M+pyYPji+ZIZxIpY5OjrOzXHciAjRtr5Y7l99K1CG1LguQKBgQDrQfIMxxtZ\nvxU/1cRmUV9l7pt5bjV5R6byXq178LxPKVYNjdZ840Q0/OpZEVqaT1xKVi35ohP1QfNjxPLlHD+K\niDAR9z6zkwjIrbwPCnb5kuXy4lpwPcmmmkva25fI7qlpHtbcuQdoBdCfr/KkKaUCMPyY89LCXgEw\n5KTDj64UywKBgQCNfbO+eZLGzhiHhtNJurresCsIGWlInv322gL8CSfBMYl6eNfUTZvUDdFhPISL\nUljKWzXDrjw0ujFSPR0XhUGtiq89H+HUTuPPYv25gVXO+HTgBFZEPl4PpA+BUsSVZy0NddneyqLk\n42Wey9omY9Q8WsdNQS5cbUvy0uG6WFoX7wKBgQDZ1jpW8pa0x2bZsQsm4vo+3G5CRnZlUp+XlWt2\ndDcp5dC0xD1zbs1dc0NcLeGDOTDv9FSl7hok42iHXXq8AygjEm/QcuwwQ1nC2HxmQP5holAiUs4D\nWHM8PWs3wFYPzE459EBoKTxeaeP/uWAn+he8q7d5uWvSZlEcANs/6e77eQKBgD21Ar0hfFfj7mK8\n9E0FeRZBsqK3omkfnhcYgZC11Xa2SgT1yvs2Va2n0RcdM5kncr3eBZav2GYOhhAdwyBM55XuE/sO\neokDVutNeuZ6d5fqV96TRaRBpvgfTvvRwxZ9hvKF4Vz+9wfn/JvCwANaKmegF6ejs7pvmF3whq2k\ndrZVAoGAX5YxQ5XMTD0QbMAl7/6qp6S58xNoVdfCkmkj1ZLKaHKIjS/benkKGlySVQVPexPfnkZx\np/Vv9yyphBoudiTBS9Uog66ueLYZqpgxlM/6OhYg86Gm3U2ycvMxYjBM1NFiyze21AqAhI+HX+Ot\nmraV2/guSgDgZAhukRZzeQ2RucI=\n-----END PRIVATE KEY-----".getBytes(CharsetUtil.US_ASCII));
                                SSLContext.setCertificateCallback(jMake, (CertificateCallback) null);
                                bio = ReferenceCountedOpenSslContext.toBIO(ByteBufAllocator.DEFAULT, selfSignedCertificate());
                                x509Chain = SSL.parseX509Chain(bio);
                                PemPrivateKey pemPrivateKey = pemPrivateKeyValueOf;
                                bio2 = ReferenceCountedOpenSslContext.toBIO(UnpooledByteBufAllocator.DEFAULT, pemPrivateKeyValueOf.retain());
                                privateKey = SSL.parsePrivateKey((long) bio2, (String) null);
                                SSL.setKeyMaterial(jNewSSL, (long) x509Chain, (long) privateKey);
                                boolean zContains = SystemPropertyUtil.contains("com.hivemq.client.internal.shaded.io.netty.handler.ssl.openssl.useKeyManagerFactory");
                                if (!z17) {
                                    if (zContains) {
                                        try {
                                            logger.info("System property 'io.netty.handler.ssl.openssl.useKeyManagerFactory' is deprecated and will be ignored when using BoringSSL");
                                        } catch (Throwable unused3) {
                                            z18 = true;
                                            logger.debug("Failed to get useKeyManagerFactory system property.");
                                            z19 = z18;
                                        }
                                    }
                                    z19 = true;
                                    pemPrivateKey.release();
                                    z11 = true;
                                    boolean z21 = z19;
                                    r52 = bio2;
                                    r14 = x509Chain;
                                    r16 = privateKey;
                                    SSL.freeSSL(jNewSSL);
                                    if (bio != 0) {
                                    }
                                    if (r52 != 0) {
                                    }
                                    if (r14 != 0) {
                                    }
                                    if (r16 != 0) {
                                    }
                                    str = SystemPropertyUtil.get("jdk.tls.namedGroups", null);
                                    if (str != null) {
                                    }
                                    strArr = strArr2;
                                    SSLContext.free(jMake);
                                    r22 = z21;
                                    r32 = z15;
                                    z10 = z16;
                                    NAMED_GROUPS = strArr;
                                    Set<String> setUnmodifiableSet42 = Collections.unmodifiableSet(linkedHashSet);
                                    AVAILABLE_OPENSSL_CIPHER_SUITES = setUnmodifiableSet42;
                                    LinkedHashSet linkedHashSet222 = new LinkedHashSet(setUnmodifiableSet42.size() * 2);
                                    while (r0.hasNext()) {
                                    }
                                    SslUtils.addIfSupported(linkedHashSet222, arrayList, SslUtils.DEFAULT_CIPHER_SUITES);
                                    SslUtils.addIfSupported(linkedHashSet222, arrayList, SslUtils.TLSV13_CIPHER_SUITES);
                                    SslUtils.addIfSupported(linkedHashSet222, arrayList, EXTRA_SUPPORTED_TLS_1_3_CIPHERS);
                                    SslUtils.useFallbackCiphersIfDefaultIsEmpty(arrayList, linkedHashSet222);
                                    List<String> listUnmodifiableList22 = Collections.unmodifiableList(arrayList);
                                    DEFAULT_CIPHERS = listUnmodifiableList22;
                                    Set<String> setUnmodifiableSet222 = Collections.unmodifiableSet(linkedHashSet222);
                                    AVAILABLE_JAVA_CIPHER_SUITES = setUnmodifiableSet222;
                                    Set<String> set222 = AVAILABLE_OPENSSL_CIPHER_SUITES;
                                    LinkedHashSet linkedHashSet322 = new LinkedHashSet(setUnmodifiableSet222.size() + set222.size());
                                    linkedHashSet322.addAll(set222);
                                    linkedHashSet322.addAll(setUnmodifiableSet222);
                                    AVAILABLE_CIPHER_SUITES = linkedHashSet322;
                                    SUPPORTS_KEYMANAGER_FACTORY = z11;
                                    USE_KEYMANAGER_FACTORY = r22;
                                    LinkedHashSet linkedHashSet422 = new LinkedHashSet(6);
                                    linkedHashSet422.add("SSLv2Hello");
                                    if (doesSupportProtocol(1, SSL.SSL_OP_NO_SSLv2)) {
                                    }
                                    if (doesSupportProtocol(2, SSL.SSL_OP_NO_SSLv3)) {
                                    }
                                    if (doesSupportProtocol(4, SSL.SSL_OP_NO_TLSv1)) {
                                    }
                                    if (doesSupportProtocol(8, SSL.SSL_OP_NO_TLSv1_1)) {
                                    }
                                    if (doesSupportProtocol(16, SSL.SSL_OP_NO_TLSv1_2)) {
                                    }
                                    if (r32 == 0) {
                                        z12 = true;
                                        TLSV13_SUPPORTED = z10;
                                    }
                                    Set<String> setUnmodifiableSet322 = Collections.unmodifiableSet(linkedHashSet422);
                                    SUPPORTED_PROTOCOLS_SET = setUnmodifiableSet322;
                                    SUPPORTS_OCSP = doesSupportOcsp();
                                    internalLogger = logger;
                                    if (internalLogger.isDebugEnabled()) {
                                    }
                                    X509Certificate.getInstance("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII));
                                    z13 = z12;
                                    JAVAX_CERTIFICATE_CREATION_SUPPORTED = z13;
                                    return;
                                }
                                z18 = SystemPropertyUtil.getBoolean("com.hivemq.client.internal.shaded.io.netty.handler.ssl.openssl.useKeyManagerFactory", true);
                                z19 = z18;
                                if (zContains) {
                                    try {
                                        logger.info("System property 'io.netty.handler.ssl.openssl.useKeyManagerFactory' is deprecated and so will be ignored in the future");
                                        z19 = z18;
                                    } catch (Throwable unused4) {
                                        logger.debug("Failed to get useKeyManagerFactory system property.");
                                        z19 = z18;
                                    }
                                }
                                pemPrivateKey.release();
                                z11 = true;
                                boolean z212 = z19;
                                r52 = bio2;
                                r14 = x509Chain;
                                r16 = privateKey;
                                SSL.freeSSL(jNewSSL);
                                if (bio != 0) {
                                    SSL.freeBIO(bio);
                                }
                                if (r52 != 0) {
                                    SSL.freeBIO((long) r52);
                                }
                                if (r14 != 0) {
                                    SSL.freeX509Chain((long) r14);
                                }
                                if (r16 != 0) {
                                    SSL.freePrivateKey((long) r16);
                                }
                                str = SystemPropertyUtil.get("jdk.tls.namedGroups", null);
                                if (str != null) {
                                    String[] strArrSplit = str.split(",");
                                    LinkedHashSet linkedHashSet5 = new LinkedHashSet(strArrSplit.length);
                                    LinkedHashSet linkedHashSet6 = new LinkedHashSet(strArrSplit.length);
                                    LinkedHashSet linkedHashSet7 = new LinkedHashSet();
                                    int length2 = strArrSplit.length;
                                    int i12 = z16 ? 1 : 0;
                                    while (i12 < length2) {
                                        String str7 = strArrSplit[i12];
                                        String openSsl2 = GroupsConverter.toOpenSsl(str7);
                                        String[] strArr5 = strArrSplit;
                                        if (SSLContext.setCurvesList(jMake, new String[]{openSsl2})) {
                                            linkedHashSet6.add(openSsl2);
                                            linkedHashSet5.add(str7);
                                        } else {
                                            linkedHashSet7.add(str7);
                                        }
                                        i12++;
                                        strArrSplit = strArr5;
                                    }
                                    if (linkedHashSet5.isEmpty()) {
                                        try {
                                            logger.info("All configured namedGroups are not supported: {}. Use default: {}.", Arrays.toString(linkedHashSet7.toArray(EmptyArrays.EMPTY_STRINGS)), Arrays.toString(DEFAULT_NAMED_GROUPS));
                                        } catch (Throwable th7) {
                                            th = th7;
                                            SSLContext.free(jMake);
                                            throw th;
                                        }
                                    } else {
                                        String[] strArr6 = EmptyArrays.EMPTY_STRINGS;
                                        String[] strArr7 = (String[]) linkedHashSet5.toArray(strArr6);
                                        if (linkedHashSet7.isEmpty()) {
                                            logger.info("Using configured namedGroups -D 'jdk.tls.namedGroup': {} ", Arrays.toString(strArr7));
                                        } else {
                                            logger.info("Using supported configured namedGroups: {}. Unsupported namedGroups: {}. ", Arrays.toString(strArr7), Arrays.toString(linkedHashSet7.toArray(strArr6)));
                                        }
                                        strArr2 = (String[]) linkedHashSet6.toArray(strArr6);
                                    }
                                }
                                strArr = strArr2;
                                SSLContext.free(jMake);
                                r22 = z212;
                                r32 = z15;
                                z10 = z16;
                                NAMED_GROUPS = strArr;
                                Set<String> setUnmodifiableSet422 = Collections.unmodifiableSet(linkedHashSet);
                                AVAILABLE_OPENSSL_CIPHER_SUITES = setUnmodifiableSet422;
                                LinkedHashSet linkedHashSet2222 = new LinkedHashSet(setUnmodifiableSet422.size() * 2);
                                for (String str8 : setUnmodifiableSet422) {
                                    if (SslUtils.isTLSv13Cipher(str8)) {
                                        linkedHashSet2222.add(str8);
                                    } else {
                                        linkedHashSet2222.add(CipherSuiteConverter.toJava(str8, "TLS"));
                                        linkedHashSet2222.add(CipherSuiteConverter.toJava(str8, "SSL"));
                                    }
                                }
                                SslUtils.addIfSupported(linkedHashSet2222, arrayList, SslUtils.DEFAULT_CIPHER_SUITES);
                                SslUtils.addIfSupported(linkedHashSet2222, arrayList, SslUtils.TLSV13_CIPHER_SUITES);
                                SslUtils.addIfSupported(linkedHashSet2222, arrayList, EXTRA_SUPPORTED_TLS_1_3_CIPHERS);
                                SslUtils.useFallbackCiphersIfDefaultIsEmpty(arrayList, linkedHashSet2222);
                                List<String> listUnmodifiableList222 = Collections.unmodifiableList(arrayList);
                                DEFAULT_CIPHERS = listUnmodifiableList222;
                                Set<String> setUnmodifiableSet2222 = Collections.unmodifiableSet(linkedHashSet2222);
                                AVAILABLE_JAVA_CIPHER_SUITES = setUnmodifiableSet2222;
                                Set<String> set2222 = AVAILABLE_OPENSSL_CIPHER_SUITES;
                                LinkedHashSet linkedHashSet3222 = new LinkedHashSet(setUnmodifiableSet2222.size() + set2222.size());
                                linkedHashSet3222.addAll(set2222);
                                linkedHashSet3222.addAll(setUnmodifiableSet2222);
                                AVAILABLE_CIPHER_SUITES = linkedHashSet3222;
                                SUPPORTS_KEYMANAGER_FACTORY = z11;
                                USE_KEYMANAGER_FACTORY = r22;
                                LinkedHashSet linkedHashSet4222 = new LinkedHashSet(6);
                                linkedHashSet4222.add("SSLv2Hello");
                                if (doesSupportProtocol(1, SSL.SSL_OP_NO_SSLv2)) {
                                    linkedHashSet4222.add("SSLv2");
                                }
                                if (doesSupportProtocol(2, SSL.SSL_OP_NO_SSLv3)) {
                                    linkedHashSet4222.add("SSLv3");
                                }
                                if (doesSupportProtocol(4, SSL.SSL_OP_NO_TLSv1)) {
                                    linkedHashSet4222.add("TLSv1");
                                }
                                if (doesSupportProtocol(8, SSL.SSL_OP_NO_TLSv1_1)) {
                                    linkedHashSet4222.add("TLSv1.1");
                                }
                                if (doesSupportProtocol(16, SSL.SSL_OP_NO_TLSv1_2)) {
                                    linkedHashSet4222.add("TLSv1.2");
                                }
                                if (r32 == 0 && doesSupportProtocol(32, SSL.SSL_OP_NO_TLSv1_3)) {
                                    linkedHashSet4222.add("TLSv1.3");
                                    z12 = true;
                                    TLSV13_SUPPORTED = true;
                                } else {
                                    z12 = true;
                                    TLSV13_SUPPORTED = z10;
                                }
                                Set<String> setUnmodifiableSet3222 = Collections.unmodifiableSet(linkedHashSet4222);
                                SUPPORTED_PROTOCOLS_SET = setUnmodifiableSet3222;
                                SUPPORTS_OCSP = doesSupportOcsp();
                                internalLogger = logger;
                                if (internalLogger.isDebugEnabled()) {
                                    internalLogger.debug("Supported protocols (OpenSSL): {} ", setUnmodifiableSet3222);
                                    internalLogger.debug("Default cipher suites (OpenSSL): {}", listUnmodifiableList222);
                                }
                                X509Certificate.getInstance("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII));
                                z13 = z12;
                                JAVAX_CERTIFICATE_CREATION_SUPPORTED = z13;
                                return;
                                logger.debug("Failed to get useKeyManagerFactory system property.");
                                z19 = z18;
                                pemPrivateKey.release();
                                z11 = true;
                                boolean z2122 = z19;
                                r52 = bio2;
                                r14 = x509Chain;
                                r16 = privateKey;
                                SSL.freeSSL(jNewSSL);
                                if (bio != 0) {
                                }
                                if (r52 != 0) {
                                }
                                if (r14 != 0) {
                                }
                                if (r16 != 0) {
                                }
                                str = SystemPropertyUtil.get("jdk.tls.namedGroups", null);
                                if (str != null) {
                                }
                                strArr = strArr2;
                                SSLContext.free(jMake);
                                r22 = z2122;
                                r32 = z15;
                                z10 = z16;
                                NAMED_GROUPS = strArr;
                                Set<String> setUnmodifiableSet4222 = Collections.unmodifiableSet(linkedHashSet);
                                AVAILABLE_OPENSSL_CIPHER_SUITES = setUnmodifiableSet4222;
                                LinkedHashSet linkedHashSet22222 = new LinkedHashSet(setUnmodifiableSet4222.size() * 2);
                                while (r0.hasNext()) {
                                }
                                SslUtils.addIfSupported(linkedHashSet22222, arrayList, SslUtils.DEFAULT_CIPHER_SUITES);
                                SslUtils.addIfSupported(linkedHashSet22222, arrayList, SslUtils.TLSV13_CIPHER_SUITES);
                                SslUtils.addIfSupported(linkedHashSet22222, arrayList, EXTRA_SUPPORTED_TLS_1_3_CIPHERS);
                                SslUtils.useFallbackCiphersIfDefaultIsEmpty(arrayList, linkedHashSet22222);
                                List<String> listUnmodifiableList2222 = Collections.unmodifiableList(arrayList);
                                DEFAULT_CIPHERS = listUnmodifiableList2222;
                                Set<String> setUnmodifiableSet22222 = Collections.unmodifiableSet(linkedHashSet22222);
                                AVAILABLE_JAVA_CIPHER_SUITES = setUnmodifiableSet22222;
                                Set<String> set22222 = AVAILABLE_OPENSSL_CIPHER_SUITES;
                                LinkedHashSet linkedHashSet32222 = new LinkedHashSet(setUnmodifiableSet22222.size() + set22222.size());
                                linkedHashSet32222.addAll(set22222);
                                linkedHashSet32222.addAll(setUnmodifiableSet22222);
                                AVAILABLE_CIPHER_SUITES = linkedHashSet32222;
                                SUPPORTS_KEYMANAGER_FACTORY = z11;
                                USE_KEYMANAGER_FACTORY = r22;
                                LinkedHashSet linkedHashSet42222 = new LinkedHashSet(6);
                                linkedHashSet42222.add("SSLv2Hello");
                                if (doesSupportProtocol(1, SSL.SSL_OP_NO_SSLv2)) {
                                }
                                if (doesSupportProtocol(2, SSL.SSL_OP_NO_SSLv3)) {
                                }
                                if (doesSupportProtocol(4, SSL.SSL_OP_NO_TLSv1)) {
                                }
                                if (doesSupportProtocol(8, SSL.SSL_OP_NO_TLSv1_1)) {
                                }
                                if (doesSupportProtocol(16, SSL.SSL_OP_NO_TLSv1_2)) {
                                }
                                if (r32 == 0) {
                                }
                                Set<String> setUnmodifiableSet32222 = Collections.unmodifiableSet(linkedHashSet42222);
                                SUPPORTED_PROTOCOLS_SET = setUnmodifiableSet32222;
                                SUPPORTS_OCSP = doesSupportOcsp();
                                internalLogger = logger;
                                if (internalLogger.isDebugEnabled()) {
                                }
                                X509Certificate.getInstance("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII));
                                z13 = z12;
                                JAVAX_CERTIFICATE_CREATION_SUPPORTED = z13;
                                return;
                            }
                            pemPrivateKey.release();
                            z11 = true;
                            boolean z21222 = z19;
                            r52 = bio2;
                            r14 = x509Chain;
                            r16 = privateKey;
                            SSL.freeSSL(jNewSSL);
                            if (bio != 0) {
                            }
                            if (r52 != 0) {
                            }
                            if (r14 != 0) {
                            }
                            if (r16 != 0) {
                            }
                            str = SystemPropertyUtil.get("jdk.tls.namedGroups", null);
                            if (str != null) {
                            }
                            strArr = strArr2;
                            SSLContext.free(jMake);
                            r22 = z21222;
                            r32 = z15;
                            z10 = z16;
                            NAMED_GROUPS = strArr;
                            Set<String> setUnmodifiableSet42222 = Collections.unmodifiableSet(linkedHashSet);
                            AVAILABLE_OPENSSL_CIPHER_SUITES = setUnmodifiableSet42222;
                            LinkedHashSet linkedHashSet222222 = new LinkedHashSet(setUnmodifiableSet42222.size() * 2);
                            while (r0.hasNext()) {
                            }
                            SslUtils.addIfSupported(linkedHashSet222222, arrayList, SslUtils.DEFAULT_CIPHER_SUITES);
                            SslUtils.addIfSupported(linkedHashSet222222, arrayList, SslUtils.TLSV13_CIPHER_SUITES);
                            SslUtils.addIfSupported(linkedHashSet222222, arrayList, EXTRA_SUPPORTED_TLS_1_3_CIPHERS);
                            SslUtils.useFallbackCiphersIfDefaultIsEmpty(arrayList, linkedHashSet222222);
                            List<String> listUnmodifiableList22222 = Collections.unmodifiableList(arrayList);
                            DEFAULT_CIPHERS = listUnmodifiableList22222;
                            Set<String> setUnmodifiableSet222222 = Collections.unmodifiableSet(linkedHashSet222222);
                            AVAILABLE_JAVA_CIPHER_SUITES = setUnmodifiableSet222222;
                            Set<String> set222222 = AVAILABLE_OPENSSL_CIPHER_SUITES;
                            LinkedHashSet linkedHashSet322222 = new LinkedHashSet(setUnmodifiableSet222222.size() + set222222.size());
                            linkedHashSet322222.addAll(set222222);
                            linkedHashSet322222.addAll(setUnmodifiableSet222222);
                            AVAILABLE_CIPHER_SUITES = linkedHashSet322222;
                            SUPPORTS_KEYMANAGER_FACTORY = z11;
                            USE_KEYMANAGER_FACTORY = r22;
                            LinkedHashSet linkedHashSet422222 = new LinkedHashSet(6);
                            linkedHashSet422222.add("SSLv2Hello");
                            if (doesSupportProtocol(1, SSL.SSL_OP_NO_SSLv2)) {
                            }
                            if (doesSupportProtocol(2, SSL.SSL_OP_NO_SSLv3)) {
                            }
                            if (doesSupportProtocol(4, SSL.SSL_OP_NO_TLSv1)) {
                            }
                            if (doesSupportProtocol(8, SSL.SSL_OP_NO_TLSv1_1)) {
                            }
                            if (doesSupportProtocol(16, SSL.SSL_OP_NO_TLSv1_2)) {
                            }
                            if (r32 == 0) {
                            }
                            Set<String> setUnmodifiableSet322222 = Collections.unmodifiableSet(linkedHashSet422222);
                            SUPPORTED_PROTOCOLS_SET = setUnmodifiableSet322222;
                            SUPPORTS_OCSP = doesSupportOcsp();
                            internalLogger = logger;
                            if (internalLogger.isDebugEnabled()) {
                            }
                            X509Certificate.getInstance("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII));
                            z13 = z12;
                            JAVAX_CERTIFICATE_CREATION_SUPPORTED = z13;
                            return;
                        } catch (Throwable th8) {
                            th = th8;
                            SSL.freeSSL(jNewSSL);
                            if (bio != 0) {
                                SSL.freeBIO(bio);
                            }
                            if (bio2 != 0) {
                                SSL.freeBIO((long) bio2);
                            }
                            if (x509Chain != 0) {
                                SSL.freeX509Chain((long) x509Chain);
                            }
                            if (privateKey != 0) {
                                SSL.freePrivateKey((long) privateKey);
                            }
                            throw th;
                        }
                        PemPrivateKey pemPrivateKeyValueOf2 = PemPrivateKey.valueOf("-----BEGIN PRIVATE KEY-----\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCCBtayYNDrM3NFnkBbwTd6gaWp\na84ENvkWzWgFGtVAe5iZUChqrAPNdgnQs7Brb3cCBYRDWOlxtnaGmhhDOoRkFMucWEyuFEWUfops\nk0PxjfeRn+JJUEEO4Zt1JslKGUz7hbBD0gCyjgxni9bdLWK/l8YakuBu1dGYF/9FTyiY3QaKOW9a\nUtYdaKMs3zFC3JIW4FDuyxbxFwoBqvLelSbpRRAH4KjqWd+2LRPNqDw+COEAmrZnfBuwZGc/ZhK9\nihorqrOYddFiWn8/GuMEBkCaQsmzhhOb9cUX5+R5jHiL3OodvKid7nJ6tGJuwdpdlYudQv6sWh4x\n0q+vRVLewaaFAgMBAAECggEAP8tPJvFtTxhNJAkCloHz0D0vpDHqQBMgntlkgayqmBqLwhyb18pR\ni0qwgh7HHc7wWqOOQuSqlEnrWRrdcI6TSe8R/sErzfTQNoznKWIPYcI/hskk4sdnQ//Yn9/Jvnsv\nU/BBjOTJxtD+sQbhAl80JcA3R+5sArURQkfzzHOL/YMqzAsn5hTzp7HZCxUqBk3KaHRxV7NefeOE\nxlZuWSmxYWfbFIs4kx19/1t7h8CHQWezw+G60G2VBtSBBxDnhBWvqG6R/wpzJ3nEhPLLY9T+XIHe\nipzdMOOOUZorfIg7M+pyYPji+ZIZxIpY5OjrOzXHciAjRtr5Y7l99K1CG1LguQKBgQDrQfIMxxtZ\nvxU/1cRmUV9l7pt5bjV5R6byXq178LxPKVYNjdZ840Q0/OpZEVqaT1xKVi35ohP1QfNjxPLlHD+K\niDAR9z6zkwjIrbwPCnb5kuXy4lpwPcmmmkva25fI7qlpHtbcuQdoBdCfr/KkKaUCMPyY89LCXgEw\n5KTDj64UywKBgQCNfbO+eZLGzhiHhtNJurresCsIGWlInv322gL8CSfBMYl6eNfUTZvUDdFhPISL\nUljKWzXDrjw0ujFSPR0XhUGtiq89H+HUTuPPYv25gVXO+HTgBFZEPl4PpA+BUsSVZy0NddneyqLk\n42Wey9omY9Q8WsdNQS5cbUvy0uG6WFoX7wKBgQDZ1jpW8pa0x2bZsQsm4vo+3G5CRnZlUp+XlWt2\ndDcp5dC0xD1zbs1dc0NcLeGDOTDv9FSl7hok42iHXXq8AygjEm/QcuwwQ1nC2HxmQP5holAiUs4D\nWHM8PWs3wFYPzE459EBoKTxeaeP/uWAn+he8q7d5uWvSZlEcANs/6e77eQKBgD21Ar0hfFfj7mK8\n9E0FeRZBsqK3omkfnhcYgZC11Xa2SgT1yvs2Va2n0RcdM5kncr3eBZav2GYOhhAdwyBM55XuE/sO\neokDVutNeuZ6d5fqV96TRaRBpvgfTvvRwxZ9hvKF4Vz+9wfn/JvCwANaKmegF6ejs7pvmF3whq2k\ndrZVAoGAX5YxQ5XMTD0QbMAl7/6qp6S58xNoVdfCkmkj1ZLKaHKIjS/benkKGlySVQVPexPfnkZx\np/Vv9yyphBoudiTBS9Uog66ueLYZqpgxlM/6OhYg86Gm3U2ycvMxYjBM1NFiyze21AqAhI+HX+Ot\nmraV2/guSgDgZAhukRZzeQ2RucI=\n-----END PRIVATE KEY-----".getBytes(CharsetUtil.US_ASCII));
                        SSLContext.setCertificateCallback(jMake, (CertificateCallback) null);
                        bio = ReferenceCountedOpenSslContext.toBIO(ByteBufAllocator.DEFAULT, selfSignedCertificate());
                        x509Chain = SSL.parseX509Chain(bio);
                        PemPrivateKey pemPrivateKey2 = pemPrivateKeyValueOf2;
                        bio2 = ReferenceCountedOpenSslContext.toBIO(UnpooledByteBufAllocator.DEFAULT, pemPrivateKeyValueOf2.retain());
                        privateKey = SSL.parsePrivateKey((long) bio2, (String) null);
                        SSL.setKeyMaterial(jNewSSL, (long) x509Chain, (long) privateKey);
                        boolean zContains2 = SystemPropertyUtil.contains("com.hivemq.client.internal.shaded.io.netty.handler.ssl.openssl.useKeyManagerFactory");
                        if (!z17) {
                        }
                        logger.debug("Failed to get useKeyManagerFactory system property.");
                        z19 = z18;
                    } catch (Throwable th9) {
                        th = th9;
                    }
                    String[] ciphers2 = SSL.getCiphers(jNewSSL);
                    length = ciphers2.length;
                    i10 = 0;
                    while (i10 < length) {
                    }
                    z16 = z20;
                    z17 = IS_BORINGSSL;
                    bio2 = z20;
                    x509Chain = length;
                    if (z17) {
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
            } catch (Throwable th11) {
                th = th11;
                z16 = false;
            }
            SSLContext.setCipherSuite(jMake, "ALL", false);
            jNewSSL = SSL.newSSL(jMake, true);
        } catch (Throwable th12) {
            th = th12;
        }
        z15 = false;
    }

    private OpenSsl() {
    }

    @Deprecated
    public static Set<String> availableCipherSuites() {
        return availableOpenSslCipherSuites();
    }

    public static Set<String> availableJavaCipherSuites() {
        return AVAILABLE_JAVA_CIPHER_SUITES;
    }

    public static Set<String> availableOpenSslCipherSuites() {
        return AVAILABLE_OPENSSL_CIPHER_SUITES;
    }

    static String checkTls13Ciphers(InternalLogger internalLogger, String str) {
        boolean z10;
        if (IS_BORINGSSL && !str.isEmpty()) {
            String[] strArr = EXTRA_SUPPORTED_TLS_1_3_CIPHERS;
            HashSet hashSet = new HashSet(strArr.length);
            Collections.addAll(hashSet, strArr);
            for (String str2 : str.split(":")) {
                if (hashSet.isEmpty() || (!hashSet.remove(str2) && !hashSet.remove(CipherSuiteConverter.toJava(str2, "TLS")))) {
                    z10 = true;
                    break;
                }
            }
            z10 = false;
            if ((!hashSet.isEmpty()) | z10) {
                if (internalLogger.isInfoEnabled()) {
                    StringBuilder sb2 = new StringBuilder(128);
                    for (String str3 : str.split(":")) {
                        sb2.append(CipherSuiteConverter.toJava(str3, "TLS"));
                        sb2.append(":");
                    }
                    sb2.setLength(sb2.length() - 1);
                    internalLogger.info("BoringSSL doesn't allow to enable or disable TLSv1.3 ciphers explicitly. Provided TLSv1.3 ciphers: '{}', default TLSv1.3 ciphers that will be used: '{}'.", sb2, EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING);
                }
                return EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING;
            }
        }
        return str;
    }

    static String[] defaultProtocols(boolean z10) {
        Set<String> set = z10 ? CLIENT_DEFAULT_PROTOCOLS : SERVER_DEFAULT_PROTOCOLS;
        if (set == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(set.size());
        for (String str : set) {
            if (SUPPORTED_PROTOCOLS_SET.contains(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(EmptyArrays.EMPTY_STRINGS);
    }

    private static boolean doesSupportOcsp() throws Throwable {
        long jMake;
        if (version() >= 268443648) {
            try {
                jMake = SSLContext.make(16, 1);
                try {
                    SSLContext.enableOcsp(jMake, false);
                    if (jMake != -1) {
                        SSLContext.free(jMake);
                    }
                    return true;
                } catch (Exception unused) {
                    if (jMake != -1) {
                        SSLContext.free(jMake);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    if (jMake != -1) {
                        SSLContext.free(jMake);
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                jMake = -1;
            } catch (Throwable th2) {
                th = th2;
                jMake = -1;
            }
        }
        return false;
    }

    private static boolean doesSupportProtocol(int i10, int i11) {
        if (i11 == 0) {
            return false;
        }
        try {
            long jMake = SSLContext.make(i10, 2);
            if (jMake != -1) {
                SSLContext.free(jMake);
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void ensureAvailability() {
        Throwable th = UNAVAILABILITY_CAUSE;
        if (th != null) {
            throw ((Error) new UnsatisfiedLinkError("failed to load the required native library").initCause(th));
        }
    }

    private static boolean initializeTcNative(String str) throws Exception {
        return Library.initialize("provided", str);
    }

    @Deprecated
    public static boolean isAlpnSupported() {
        return ((long) version()) >= 268443648;
    }

    public static boolean isAvailable() {
        return UNAVAILABILITY_CAUSE == null;
    }

    static boolean isBoringSSL() {
        return IS_BORINGSSL;
    }

    public static boolean isCipherSuiteAvailable(String str) {
        String openSsl = CipherSuiteConverter.toOpenSsl(str, IS_BORINGSSL);
        if (openSsl != null) {
            str = openSsl;
        }
        return AVAILABLE_OPENSSL_CIPHER_SUITES.contains(str);
    }

    public static boolean isOcspSupported() {
        return SUPPORTS_OCSP;
    }

    static boolean isOptionSupported(SslContextOption<?> sslContextOption) {
        if (isAvailable()) {
            if (sslContextOption == OpenSslContextOption.USE_TASKS) {
                return true;
            }
            if (isBoringSSL()) {
                return sslContextOption == OpenSslContextOption.ASYNC_PRIVATE_KEY_METHOD || sslContextOption == OpenSslContextOption.PRIVATE_KEY_METHOD || sslContextOption == OpenSslContextOption.CERTIFICATE_COMPRESSION_ALGORITHMS || sslContextOption == OpenSslContextOption.TLS_FALSE_START || sslContextOption == OpenSslContextOption.MAX_CERTIFICATE_LIST_BYTES;
            }
        }
        return false;
    }

    static boolean isSessionCacheSupported() {
        return ((long) version()) >= 269484032;
    }

    static boolean isTlsv13Supported() {
        return TLSV13_SUPPORTED;
    }

    private static void loadTcNative() throws Exception {
        String strNormalizedOs = PlatformDependent.normalizedOs();
        String strNormalizedArch = PlatformDependent.normalizedArch();
        LinkedHashSet linkedHashSet = new LinkedHashSet(5);
        if ("linux".equals(strNormalizedOs)) {
            Iterator<String> it = PlatformDependent.normalizedLinuxClassifiers().iterator();
            while (it.hasNext()) {
                linkedHashSet.add("netty_tcnative_" + strNormalizedOs + '_' + strNormalizedArch + "_" + it.next());
            }
            linkedHashSet.add("netty_tcnative_" + strNormalizedOs + '_' + strNormalizedArch);
            linkedHashSet.add("netty_tcnative_" + strNormalizedOs + '_' + strNormalizedArch + "_fedora");
        } else {
            linkedHashSet.add("netty_tcnative_" + strNormalizedOs + '_' + strNormalizedArch);
        }
        linkedHashSet.add("netty_tcnative_" + strNormalizedArch);
        linkedHashSet.add("netty_tcnative");
        NativeLibraryLoader.loadFirstAvailable(PlatformDependent.getClassLoader(SSLContext.class), (String[]) linkedHashSet.toArray(EmptyArrays.EMPTY_STRINGS));
    }

    static long memoryAddress(ByteBuf byteBuf) {
        return byteBuf.hasMemoryAddress() ? byteBuf.memoryAddress() : Buffer.address(byteBuf.internalNioBuffer(0, byteBuf.readableBytes()));
    }

    private static Set<String> protocols(String str) {
        HashSet hashSet = null;
        String str2 = SystemPropertyUtil.get(str, null);
        if (str2 != null) {
            hashSet = new HashSet();
            for (String str3 : str2.split(",")) {
                hashSet.add(str3.trim());
            }
        }
        return hashSet;
    }

    static void releaseIfNeeded(ReferenceCounted referenceCounted) {
        if (referenceCounted.refCnt() > 0) {
            ReferenceCountUtil.safeRelease(referenceCounted);
        }
    }

    static java.security.cert.X509Certificate selfSignedCertificate() throws java.security.cert.CertificateException {
        return (java.security.cert.X509Certificate) SslContext.X509_CERT_FACTORY.generateCertificate(new ByteArrayInputStream("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII)));
    }

    @Deprecated
    public static boolean supportsHostnameValidation() {
        return isAvailable();
    }

    public static boolean supportsKeyManagerFactory() {
        return SUPPORTS_KEYMANAGER_FACTORY;
    }

    public static Throwable unavailabilityCause() {
        return UNAVAILABILITY_CAUSE;
    }

    static boolean useKeyManagerFactory() {
        return USE_KEYMANAGER_FACTORY;
    }

    public static int version() {
        if (isAvailable()) {
            return SSL.version();
        }
        return -1;
    }

    public static String versionString() {
        if (isAvailable()) {
            return SSL.versionString();
        }
        return null;
    }
}