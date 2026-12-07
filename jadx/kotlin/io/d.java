package kotlin.io;

import androidx.collection.n3;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import qd.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: FileReadWrite.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001e\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a(\u0010\t\u001a\u00020\b*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b\t\u0010\n\u001a\u001e\u0010\f\u001a\u00020\u000b*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\f\u0010\r\u001a(\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001e\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0015\u001a\u00020\u0014*\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u0019\u001a\u00020\u0018*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001b\u001a\u00020\u0018*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001a\u001a\u001b\u0010\u001d\u001a\u00020\u001c*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010 \u001a\u00020\u0018*\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b \u0010!\u001a#\u0010\"\u001a\u00020\u0018*\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\"\u0010!\u001a#\u0010$\u001a\u00020\u0018*\u00020#2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010(\u001a\n '*\u0004\u0018\u00010&0&*\u00020\u0001H\u0000¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010-\u001a\u00020,2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020&H\u0000¢\u0006\u0004\b-\u0010.\u001aI\u00105\u001a\u00020\u0018*\u00020\u000026\u00104\u001a2\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020\u00180/¢\u0006\u0004\b5\u00106\u001aQ\u00108\u001a\u00020\u0018*\u00020\u00002\u0006\u00107\u001a\u00020\u000626\u00104\u001a2\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020\u00180/¢\u0006\u0004\b8\u00109\u001a>\u0010<\u001a\u00020\u0018*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012!\u00104\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(;\u0012\u0004\u0012\u00020\u00180:¢\u0006\u0004\b<\u0010=\u001a\u0014\u0010?\u001a\u00020>*\u00020\u0000H\u0087\b¢\u0006\u0004\b?\u0010@\u001a\u0014\u0010B\u001a\u00020A*\u00020\u0000H\u0087\b¢\u0006\u0004\bB\u0010C\u001a!\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001c0D*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\bE\u0010F\u001aN\u0010J\u001a\u00028\u0000\"\u0004\b\u0000\u0010G*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0018\u0010I\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0H\u0012\u0004\u0012\u00028\u00000:H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\bJ\u0010K\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006L"}, d2 = {"Ljava/io/File;", "Ljava/nio/charset/Charset;", "charset", "Ljava/io/InputStreamReader;", "E", "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/io/InputStreamReader;", "", "bufferSize", "Ljava/io/BufferedReader;", "k", "(Ljava/io/File;Ljava/nio/charset/Charset;I)Ljava/io/BufferedReader;", "Ljava/io/OutputStreamWriter;", "M", "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/io/OutputStreamWriter;", "Ljava/io/BufferedWriter;", "m", "(Ljava/io/File;Ljava/nio/charset/Charset;I)Ljava/io/BufferedWriter;", "Ljava/io/PrintWriter;", "w", "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/io/PrintWriter;", "", "y", "(Ljava/io/File;)[B", "array", "", "I", "(Ljava/io/File;[B)V", "h", "", "C", "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;", "text", "J", "(Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;)V", "i", "Ljava/io/OutputStream;", "L", "(Ljava/io/OutputStream;Ljava/lang/String;Ljava/nio/charset/Charset;)V", "Ljava/nio/charset/CharsetEncoder;", "kotlin.jvm.PlatformType", "u", "(Ljava/nio/charset/Charset;)Ljava/nio/charset/CharsetEncoder;", "chunkSize", "encoder", "Ljava/nio/ByteBuffer;", "o", "(ILjava/nio/charset/CharsetEncoder;)Ljava/nio/ByteBuffer;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "buffer", "bytesRead", "action", "q", "(Ljava/io/File;Lkotlin/jvm/functions/Function2;)V", "blockSize", "p", "(Ljava/io/File;ILkotlin/jvm/functions/Function2;)V", "Lkotlin/Function1;", "line", "r", "(Ljava/io/File;Ljava/nio/charset/Charset;Lkotlin/jvm/functions/Function1;)V", "Ljava/io/FileInputStream;", "t", "(Ljava/io/File;)Ljava/io/FileInputStream;", "Ljava/io/FileOutputStream;", "v", "(Ljava/io/File;)Ljava/io/FileOutputStream;", "", "z", "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/util/List;", "T", "Lkotlin/sequences/Sequence;", "block", "G", "(Ljava/io/File;Ljava/nio/charset/Charset;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/io/FilesKt")
@SourceDebugExtension({"SMAP\nFileReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileReadWrite.kt\nkotlin/io/FilesKt__FileReadWriteKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
public class d extends b {
    public static /* synthetic */ List A(File file, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        return z(file, charset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(ArrayList arrayList, String it) {
        Intrinsics.p(it, "it");
        arrayList.add(it);
        return Unit.f107790a;
    }

    @l
    public static final String C(@l File file, @l Charset charset) throws IOException {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strM = TextStreamsKt.m(inputStreamReader);
            inputStreamReader.close();
            return strM;
        } finally {
        }
    }

    public static /* synthetic */ String D(File file, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        return C(file, charset);
    }

    @InlineOnly
    private static final InputStreamReader E(File file, Charset charset) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        return new InputStreamReader(new FileInputStream(file), charset);
    }

    static /* synthetic */ InputStreamReader F(File file, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        return new InputStreamReader(new FileInputStream(file), charset);
    }

    public static final <T> T G(@l File file, @l Charset charset, @l Function1<? super Sequence<String>, ? extends T> block) throws IOException {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(block, "block");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), 8192);
        try {
            T tInvoke = block.invoke(TextStreamsKt.i(bufferedReader));
            bufferedReader.close();
            return tInvoke;
        } finally {
        }
    }

    public static Object H(File file, Charset charset, Function1 block, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(block, "block");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), 8192);
        try {
            Object objInvoke = block.invoke(TextStreamsKt.i(bufferedReader));
            bufferedReader.close();
            return objInvoke;
        } finally {
        }
    }

    public static void I(@l File file, @l byte[] array) throws IOException {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(array, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(array);
            Unit unit = Unit.f107790a;
            fileOutputStream.close();
        } finally {
        }
    }

    public static final void J(@l File file, @l String text, @l Charset charset) throws IOException {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(text, "text");
        Intrinsics.p(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            L(fileOutputStream, text, charset);
            Unit unit = Unit.f107790a;
            fileOutputStream.close();
        } finally {
        }
    }

    public static /* synthetic */ void K(File file, String str, Charset charset, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            charset = Charsets.f108688b;
        }
        J(file, str, charset);
    }

    public static void L(@l OutputStream outputStream, @l String text, @l Charset charset) throws IOException {
        Intrinsics.p(outputStream, "<this>");
        Intrinsics.p(text, "text");
        Intrinsics.p(charset, "charset");
        if (text.length() < 16384) {
            byte[] bytes = text.getBytes(charset);
            Intrinsics.o(bytes, "getBytes(...)");
            outputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderU = u(charset);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        Intrinsics.m(charsetEncoderU);
        ByteBuffer byteBufferO = o(8192, charsetEncoderU);
        int i10 = 0;
        int i11 = 0;
        while (i10 < text.length()) {
            int iMin = Math.min(8192 - i11, text.length() - i10);
            int i12 = i10 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            Intrinsics.o(cArrArray, "array(...)");
            text.getChars(i10, i12, cArrArray, i11);
            charBufferAllocate.limit(iMin + i11);
            i11 = 1;
            if (!charsetEncoderU.encode(charBufferAllocate, byteBufferO, i12 == text.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            outputStream.write(byteBufferO.array(), 0, byteBufferO.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i11 = 0;
            }
            charBufferAllocate.clear();
            byteBufferO.clear();
            i10 = i12;
        }
    }

    @InlineOnly
    private static final OutputStreamWriter M(File file, Charset charset) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        return new OutputStreamWriter(new FileOutputStream(file), charset);
    }

    static /* synthetic */ OutputStreamWriter N(File file, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        return new OutputStreamWriter(new FileOutputStream(file), charset);
    }

    public static final void h(@l File file, @l byte[] array) throws IOException {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(array, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            fileOutputStream.write(array);
            Unit unit = Unit.f107790a;
            fileOutputStream.close();
        } finally {
        }
    }

    public static final void i(@l File file, @l String text, @l Charset charset) throws IOException {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(text, "text");
        Intrinsics.p(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            L(fileOutputStream, text, charset);
            Unit unit = Unit.f107790a;
            fileOutputStream.close();
        } finally {
        }
    }

    public static /* synthetic */ void j(File file, String str, Charset charset, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            charset = Charsets.f108688b;
        }
        i(file, str, charset);
    }

    @InlineOnly
    private static final BufferedReader k(File file, Charset charset, int i10) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        return new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), i10);
    }

    static /* synthetic */ BufferedReader l(File file, Charset charset, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        if ((i11 & 2) != 0) {
            i10 = 8192;
        }
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        return new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), i10);
    }

    @InlineOnly
    private static final BufferedWriter m(File file, Charset charset, int i10) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        return new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset), i10);
    }

    static /* synthetic */ BufferedWriter n(File file, Charset charset, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        if ((i11 & 2) != 0) {
            i10 = 8192;
        }
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        return new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset), i10);
    }

    @l
    public static ByteBuffer o(int i10, @l CharsetEncoder encoder) {
        Intrinsics.p(encoder, "encoder");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10 * ((int) Math.ceil(encoder.maxBytesPerChar())));
        Intrinsics.o(byteBufferAllocate, "allocate(...)");
        return byteBufferAllocate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [byte[], java.lang.Object] */
    public static final void p(@l File file, int i10, @l Function2<? super byte[], ? super Integer, Unit> action) throws IOException {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(action, "action");
        if (i10 < 512) {
            i10 = 512;
        }
        ?? r22 = new byte[i10];
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i11 = fileInputStream.read(r22);
                if (i11 <= 0) {
                    Unit unit = Unit.f107790a;
                    fileInputStream.close();
                    return;
                }
                action.invoke(r22, Integer.valueOf(i11));
            } finally {
            }
        }
    }

    public static final void q(@l File file, @l Function2<? super byte[], ? super Integer, Unit> action) throws IOException {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(action, "action");
        p(file, 4096, action);
    }

    public static final void r(@l File file, @l Charset charset, @l Function1<? super String, Unit> action) throws IOException {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(action, "action");
        TextStreamsKt.h(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), action);
    }

    public static /* synthetic */ void s(File file, Charset charset, Function1 function1, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        r(file, charset, function1);
    }

    @InlineOnly
    private static final FileInputStream t(File file) {
        Intrinsics.p(file, "<this>");
        return new FileInputStream(file);
    }

    public static CharsetEncoder u(@l Charset charset) {
        Intrinsics.p(charset, "<this>");
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        return charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
    }

    @InlineOnly
    private static final FileOutputStream v(File file) {
        Intrinsics.p(file, "<this>");
        return new FileOutputStream(file);
    }

    @InlineOnly
    private static final PrintWriter w(File file, Charset charset) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        return new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset), 8192));
    }

    static /* synthetic */ PrintWriter x(File file, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        return new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset), 8192));
    }

    @l
    public static byte[] y(@l File file) throws IOException {
        Intrinsics.p(file, "<this>");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > n3.f6103c) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i10 = (int) length;
            byte[] bArrCopyOf = new byte[i10];
            int i11 = i10;
            int i12 = 0;
            while (i11 > 0) {
                int i13 = fileInputStream.read(bArrCopyOf, i12, i11);
                if (i13 < 0) {
                    break;
                }
                i11 -= i13;
                i12 += i13;
            }
            if (i11 > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i12);
                Intrinsics.o(bArrCopyOf, "copyOf(...)");
            } else {
                int i14 = fileInputStream.read();
                if (i14 != -1) {
                    a aVar = new a(8193);
                    aVar.write(i14);
                    ByteStreamsKt.l(fileInputStream, aVar, 0, 2, null);
                    int size = aVar.size() + i10;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrA = aVar.a();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    Intrinsics.o(bArrCopyOf, "copyOf(...)");
                    ArraysKt.v0(bArrA, bArrCopyOf, i10, 0, aVar.size());
                }
            }
            fileInputStream.close();
            return bArrCopyOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.a(fileInputStream, th);
                throw th2;
            }
        }
    }

    @l
    public static final List<String> z(@l File file, @l Charset charset) throws IOException {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(charset, "charset");
        final ArrayList arrayList = new ArrayList();
        r(file, charset, new Function1() { // from class: kotlin.io.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d.B(arrayList, (String) obj);
            }
        });
        return arrayList;
    }
}