package kotlin.io.path;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.internal.InlineOnly;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: PathReadWrite.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\n\u001a2\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004H\u0087\b¢\u0006\u0004\b\u0007\u0010\b\u001a<\u0010\f\u001a\u00020\u000b*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\t2\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004H\u0087\b¢\u0006\u0004\b\f\u0010\r\u001a2\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004H\u0087\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a<\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\t2\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004H\u0087\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0014\u0010\u0015\u001a\u00020\u0014*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a0\u0010\u0019\u001a\u00020\u0018*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00142\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004H\u0087\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\u0018*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0014H\u0087\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001e\u001a\u00020\u001d*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a9\u0010\"\u001a\u00020\u0018*\u00020\u00002\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010#\u001a%\u0010$\u001a\u00020\u0018*\u00020\u00002\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b$\u0010%\u001aD\u0010+\u001a\u00020\u0018*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012!\u0010*\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00180&H\u0087\bø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a(\u0010.\u001a\u00020-*\u00020\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004H\u0087\b¢\u0006\u0004\b.\u0010/\u001a(\u00101\u001a\u000200*\u00020\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004H\u0087\b¢\u0006\u0004\b1\u00102\u001a$\u00104\u001a\b\u0012\u0004\u0012\u00020\u001d03*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b4\u00105\u001aN\u00109\u001a\u00028\u0000\"\u0004\b\u0000\u00106*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0018\u00108\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d07\u0012\u0004\u0012\u00028\u00000&H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b9\u0010:\u001a@\u0010=\u001a\u00020\u0000*\u00020\u00002\f\u0010<\u001a\b\u0012\u0004\u0012\u00020 0;2\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004H\u0087\b¢\u0006\u0004\b=\u0010>\u001a@\u0010?\u001a\u00020\u0000*\u00020\u00002\f\u0010<\u001a\b\u0012\u0004\u0012\u00020 072\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004H\u0087\b¢\u0006\u0004\b?\u0010@\u001a,\u0010A\u001a\u00020\u0000*\u00020\u00002\f\u0010<\u001a\b\u0012\u0004\u0012\u00020 0;2\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\bA\u0010B\u001a,\u0010C\u001a\u00020\u0000*\u00020\u00002\f\u0010<\u001a\b\u0012\u0004\u0012\u00020 072\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\bC\u0010D\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006E"}, d2 = {"Ljava/nio/file/Path;", "Ljava/nio/charset/Charset;", "charset", "", "Ljava/nio/file/OpenOption;", "options", "Ljava/io/InputStreamReader;", "u", "(Ljava/nio/file/Path;Ljava/nio/charset/Charset;[Ljava/nio/file/OpenOption;)Ljava/io/InputStreamReader;", "", "bufferSize", "Ljava/io/BufferedReader;", "h", "(Ljava/nio/file/Path;Ljava/nio/charset/Charset;I[Ljava/nio/file/OpenOption;)Ljava/io/BufferedReader;", "Ljava/io/OutputStreamWriter;", "F", "(Ljava/nio/file/Path;Ljava/nio/charset/Charset;[Ljava/nio/file/OpenOption;)Ljava/io/OutputStreamWriter;", "Ljava/io/BufferedWriter;", "j", "(Ljava/nio/file/Path;Ljava/nio/charset/Charset;I[Ljava/nio/file/OpenOption;)Ljava/io/BufferedWriter;", "", "p", "(Ljava/nio/file/Path;)[B", "array", "", "y", "(Ljava/nio/file/Path;[B[Ljava/nio/file/OpenOption;)V", "a", "(Ljava/nio/file/Path;[B)V", "", "s", "(Ljava/nio/file/Path;Ljava/nio/charset/Charset;)Ljava/lang/String;", "", "text", "D", "(Ljava/nio/file/Path;Ljava/lang/CharSequence;Ljava/nio/charset/Charset;[Ljava/nio/file/OpenOption;)V", "f", "(Ljava/nio/file/Path;Ljava/lang/CharSequence;Ljava/nio/charset/Charset;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "line", "action", "l", "(Ljava/nio/file/Path;Ljava/nio/charset/Charset;Lkotlin/jvm/functions/Function1;)V", "Ljava/io/InputStream;", "n", "(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/io/InputStream;", "Ljava/io/OutputStream;", "o", "(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/io/OutputStream;", "", "q", "(Ljava/nio/file/Path;Ljava/nio/charset/Charset;)Ljava/util/List;", "T", "Lkotlin/sequences/Sequence;", "block", "w", "(Ljava/nio/file/Path;Ljava/nio/charset/Charset;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "lines", "z", "(Ljava/nio/file/Path;Ljava/lang/Iterable;Ljava/nio/charset/Charset;[Ljava/nio/file/OpenOption;)Ljava/nio/file/Path;", "A", "(Ljava/nio/file/Path;Lkotlin/sequences/Sequence;Ljava/nio/charset/Charset;[Ljava/nio/file/OpenOption;)Ljava/nio/file/Path;", "b", "(Ljava/nio/file/Path;Ljava/lang/Iterable;Ljava/nio/charset/Charset;)Ljava/nio/file/Path;", "c", "(Ljava/nio/file/Path;Lkotlin/sequences/Sequence;Ljava/nio/charset/Charset;)Ljava/nio/file/Path;", "kotlin-stdlib-jdk7"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/io/path/PathsKt")
@SourceDebugExtension({"SMAP\nPathReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathReadWrite.kt\nkotlin/io/path/PathsKt__PathReadWriteKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ReadWrite.kt\nkotlin/io/TextStreamsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,327:1\n1#2:328\n1#2:330\n57#3:329\n1321#4,2:331\n*S KotlinDebug\n*F\n+ 1 PathReadWrite.kt\nkotlin/io/path/PathsKt__PathReadWriteKt\n*L\n208#1:330\n208#1:329\n208#1:331,2\n*E\n"})
class g {
    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path A(Path path, Sequence<? extends CharSequence> lines, Charset charset, OpenOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(lines, "lines");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(options, "options");
        Path pathWrite = Files.write(path, SequencesKt.l0(lines), charset, (OpenOption[]) Arrays.copyOf(options, options.length));
        Intrinsics.o(pathWrite, "write(...)");
        return pathWrite;
    }

    static /* synthetic */ Path B(Path path, Iterable lines, Charset charset, OpenOption[] options, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(lines, "lines");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(options, "options");
        Path pathWrite = Files.write(path, lines, charset, (OpenOption[]) Arrays.copyOf(options, options.length));
        Intrinsics.o(pathWrite, "write(...)");
        return pathWrite;
    }

    static /* synthetic */ Path C(Path path, Sequence lines, Charset charset, OpenOption[] options, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(lines, "lines");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(options, "options");
        Path pathWrite = Files.write(path, SequencesKt.l0(lines), charset, (OpenOption[]) Arrays.copyOf(options, options.length));
        Intrinsics.o(pathWrite, "write(...)");
        return pathWrite;
    }

    @SinceKotlin(version = "1.5")
    public static final void D(@qd.l Path path, @qd.l CharSequence text, @qd.l Charset charset, @qd.l OpenOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(text, "text");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(options, "options");
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length));
        try {
            if (text instanceof String) {
                Intrinsics.m(outputStreamNewOutputStream);
                FilesKt.L(outputStreamNewOutputStream, (String) text, charset);
            } else {
                CharsetEncoder charsetEncoderU = FilesKt.u(charset);
                CharBuffer charBufferAsReadOnlyBuffer = text instanceof CharBuffer ? ((CharBuffer) text).asReadOnlyBuffer() : CharBuffer.wrap(text);
                int iMin = Math.min(text.length(), 8192);
                Intrinsics.m(charsetEncoderU);
                ByteBuffer byteBufferO = FilesKt.o(iMin, charsetEncoderU);
                while (charBufferAsReadOnlyBuffer.hasRemaining()) {
                    if (charsetEncoderU.encode(charBufferAsReadOnlyBuffer, byteBufferO, true).isError()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    outputStreamNewOutputStream.write(byteBufferO.array(), 0, byteBufferO.position());
                    byteBufferO.clear();
                }
            }
            Unit unit = Unit.f107790a;
            CloseableKt.a(outputStreamNewOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.a(outputStreamNewOutputStream, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ void E(Path path, CharSequence charSequence, Charset charset, OpenOption[] openOptionArr, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            charset = Charsets.f108688b;
        }
        D(path, charSequence, charset, openOptionArr);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final OutputStreamWriter F(Path path, Charset charset, OpenOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(options, "options");
        return new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset);
    }

    static /* synthetic */ OutputStreamWriter G(Path path, Charset charset, OpenOption[] options, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(options, "options");
        return new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final void a(Path path, byte[] array) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(array, "array");
        Files.write(path, array, StandardOpenOption.APPEND);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path b(Path path, Iterable<? extends CharSequence> lines, Charset charset) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(lines, "lines");
        Intrinsics.p(charset, "charset");
        Path pathWrite = Files.write(path, lines, charset, StandardOpenOption.APPEND);
        Intrinsics.o(pathWrite, "write(...)");
        return pathWrite;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path c(Path path, Sequence<? extends CharSequence> lines, Charset charset) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(lines, "lines");
        Intrinsics.p(charset, "charset");
        Path pathWrite = Files.write(path, SequencesKt.l0(lines), charset, StandardOpenOption.APPEND);
        Intrinsics.o(pathWrite, "write(...)");
        return pathWrite;
    }

    static /* synthetic */ Path d(Path path, Iterable lines, Charset charset, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(lines, "lines");
        Intrinsics.p(charset, "charset");
        Path pathWrite = Files.write(path, lines, charset, StandardOpenOption.APPEND);
        Intrinsics.o(pathWrite, "write(...)");
        return pathWrite;
    }

    static /* synthetic */ Path e(Path path, Sequence lines, Charset charset, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(lines, "lines");
        Intrinsics.p(charset, "charset");
        Path pathWrite = Files.write(path, SequencesKt.l0(lines), charset, StandardOpenOption.APPEND);
        Intrinsics.o(pathWrite, "write(...)");
        return pathWrite;
    }

    @SinceKotlin(version = "1.5")
    public static final void f(@qd.l Path path, @qd.l CharSequence text, @qd.l Charset charset) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(text, "text");
        Intrinsics.p(charset, "charset");
        D(path, text, charset, StandardOpenOption.APPEND);
    }

    public static /* synthetic */ void g(Path path, CharSequence charSequence, Charset charset, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            charset = Charsets.f108688b;
        }
        f(path, charSequence, charset);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final BufferedReader h(Path path, Charset charset, int i10, OpenOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(options, "options");
        return new BufferedReader(new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset), i10);
    }

    static /* synthetic */ BufferedReader i(Path path, Charset charset, int i10, OpenOption[] options, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        if ((i11 & 2) != 0) {
            i10 = 8192;
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(options, "options");
        return new BufferedReader(new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset), i10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final BufferedWriter j(Path path, Charset charset, int i10, OpenOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(options, "options");
        return new BufferedWriter(new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset), i10);
    }

    static /* synthetic */ BufferedWriter k(Path path, Charset charset, int i10, OpenOption[] options, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        if ((i11 & 2) != 0) {
            i10 = 8192;
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(options, "options");
        return new BufferedWriter(new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset), i10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final void l(Path path, Charset charset, Function1<? super String, Unit> action) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(action, "action");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        Intrinsics.o(bufferedReaderNewBufferedReader, "newBufferedReader(...)");
        try {
            Iterator it = TextStreamsKt.i(bufferedReaderNewBufferedReader).iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            Unit unit = Unit.f107790a;
            bufferedReaderNewBufferedReader.close();
        } finally {
        }
    }

    static void m(Path path, Charset charset, Function1 action, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(action, "action");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        Intrinsics.o(bufferedReaderNewBufferedReader, "newBufferedReader(...)");
        try {
            Iterator it = TextStreamsKt.i(bufferedReaderNewBufferedReader).iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            Unit unit = Unit.f107790a;
            bufferedReaderNewBufferedReader.close();
        } finally {
        }
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final InputStream n(Path path, OpenOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        InputStream inputStreamNewInputStream = Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length));
        Intrinsics.o(inputStreamNewInputStream, "newInputStream(...)");
        return inputStreamNewInputStream;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final OutputStream o(Path path, OpenOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length));
        Intrinsics.o(outputStreamNewOutputStream, "newOutputStream(...)");
        return outputStreamNewOutputStream;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final byte[] p(Path path) throws IOException {
        Intrinsics.p(path, "<this>");
        byte[] allBytes = Files.readAllBytes(path);
        Intrinsics.o(allBytes, "readAllBytes(...)");
        return allBytes;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final List<String> q(Path path, Charset charset) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        List<String> allLines = Files.readAllLines(path, charset);
        Intrinsics.o(allLines, "readAllLines(...)");
        return allLines;
    }

    static /* synthetic */ List r(Path path, Charset charset, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        List<String> allLines = Files.readAllLines(path, charset);
        Intrinsics.o(allLines, "readAllLines(...)");
        return allLines;
    }

    @SinceKotlin(version = "1.5")
    @qd.l
    public static final String s(@qd.l Path path, @qd.l Charset charset) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(new OpenOption[0], 0)), charset);
        try {
            String strM = TextStreamsKt.m(inputStreamReader);
            inputStreamReader.close();
            return strM;
        } finally {
        }
    }

    public static /* synthetic */ String t(Path path, Charset charset, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        return s(path, charset);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final InputStreamReader u(Path path, Charset charset, OpenOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(options, "options");
        return new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset);
    }

    static /* synthetic */ InputStreamReader v(Path path, Charset charset, OpenOption[] options, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(options, "options");
        return new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final <T> T w(Path path, Charset charset, Function1<? super Sequence<String>, ? extends T> block) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(block, "block");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        try {
            Intrinsics.m(bufferedReaderNewBufferedReader);
            T tInvoke = block.invoke(TextStreamsKt.i(bufferedReaderNewBufferedReader));
            CloseableKt.a(bufferedReaderNewBufferedReader, null);
            return tInvoke;
        } finally {
        }
    }

    static /* synthetic */ Object x(Path path, Charset charset, Function1 block, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(block, "block");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        try {
            Intrinsics.m(bufferedReaderNewBufferedReader);
            Object objInvoke = block.invoke(TextStreamsKt.i(bufferedReaderNewBufferedReader));
            CloseableKt.a(bufferedReaderNewBufferedReader, null);
            return objInvoke;
        } finally {
        }
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final void y(Path path, byte[] array, OpenOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(array, "array");
        Intrinsics.p(options, "options");
        Files.write(path, array, (OpenOption[]) Arrays.copyOf(options, options.length));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path z(Path path, Iterable<? extends CharSequence> lines, Charset charset, OpenOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(lines, "lines");
        Intrinsics.p(charset, "charset");
        Intrinsics.p(options, "options");
        Path pathWrite = Files.write(path, lines, charset, (OpenOption[]) Arrays.copyOf(options, options.length));
        Intrinsics.o(pathWrite, "write(...)");
        return pathWrite;
    }
}