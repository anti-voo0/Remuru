package ya;

import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import qd.l;

/* JADX INFO: compiled from: EncryptUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lya/b;", "", "<init>", "()V", "a", "NetworkModule_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final String f119851b = "DES/ECB/PKCS5Padding";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private static final String f119852c = "DES";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f119850a = new a();

    /* JADX INFO: compiled from: EncryptUtils.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\rJ\u001d\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\rJ\u001d\u0010\u0019\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\rR\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, d2 = {"Lya/b$a;", "", "<init>", "()V", "", "token", "", "len", "f", "(Ljava/lang/String;I)Ljava/lang/String;", "key1", "key2", "g", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "hex", "", "d", "(Ljava/lang/String;)[B", "input", "h", "(Ljava/lang/String;)Ljava/lang/String;", "key", "body", "c", "b", "e", "DEFAULT_DES_ALGORITHM", "Ljava/lang/String;", "DEFAULT_KEY_ALGORITHM", "NetworkModule_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        private final byte[] d(String str) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) (CharsKt.G(str.charAt(i11 + 1), 16) | (CharsKt.G(str.charAt(i11), 16) << 4));
            }
            return bArr;
        }

        private final String f(String str, int i10) {
            int length = str.length() / i10;
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append(str.charAt((i11 % length) + (i11 * length)));
            }
            return sb2.toString();
        }

        private final String g(String str, String str2) {
            byte[] bArrD = d(str);
            byte[] bArrD2 = d(str2);
            int length = bArrD.length;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                bArr[i10] = (byte) (bArrD[i10] ^ bArrD2[i10 % bArrD2.length]);
            }
            return za.a.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence i(byte b10) {
            return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        }

        @l
        public final String b(@l String key, @l String body) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
            Intrinsics.p(key, "key");
            Intrinsics.p(body, "body");
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(d(key)));
            Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
            cipher.init(2, secretKeyGenerateSecret);
            byte[] bArrDoFinal = cipher.doFinal(d(body));
            Intrinsics.o(bArrDoFinal, "doFinal(...)");
            return new String(bArrDoFinal, Charsets.f108688b);
        }

        @l
        public final String c(@l String key, @l String body) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
            Intrinsics.p(key, "key");
            Intrinsics.p(body, "body");
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(d(key)));
            Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
            cipher.init(1, secretKeyGenerateSecret);
            byte[] bytes = body.getBytes(Charsets.f108688b);
            Intrinsics.o(bytes, "getBytes(...)");
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            Intrinsics.o(bArrDoFinal, "doFinal(...)");
            return za.a.a(bArrDoFinal);
        }

        @l
        public final String e(@l String key1, @l String key2) {
            Intrinsics.p(key1, "key1");
            Intrinsics.p(key2, "key2");
            return g(f(key1, 16), f(key2, 8));
        }

        @l
        public final String h(@l String input) throws NoSuchAlgorithmException {
            Intrinsics.p(input, "input");
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = input.getBytes(Charsets.f108688b);
            Intrinsics.o(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            Intrinsics.o(bArrDigest, "digest(...)");
            return ArraysKt.xh(bArrDigest, "", null, null, 0, null, new ya.a(), 30, null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }
}