package kotlin.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import qd.l;

/* JADX INFO: compiled from: ReadWrite.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a\u001e\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001e\u0010\b\u001a\u00020\u0007*\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000e\u001a\u00020\f*\u00020\u00002\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aD\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0013*\u00020\u00002\u0018\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0014\u0012\u0004\u0012\u00028\u00000\nH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0014\u0010\u0019\u001a\u00020\u0018*\u00020\u000bH\u0087\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014*\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001d\u001a\u00020\u000b*\u00020\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010!\u001a\u00020 *\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b!\u0010\"\u001a\u001e\u0010&\u001a\u00020\u000b*\u00020#2\b\b\u0002\u0010%\u001a\u00020$H\u0087\b¢\u0006\u0004\b&\u0010'\u001a\u0011\u0010)\u001a\u00020(*\u00020#¢\u0006\u0004\b)\u0010*\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006+"}, d2 = {"Ljava/io/Reader;", "", "bufferSize", "Ljava/io/BufferedReader;", "b", "(Ljava/io/Reader;I)Ljava/io/BufferedReader;", "Ljava/io/Writer;", "Ljava/io/BufferedWriter;", "c", "(Ljava/io/Writer;I)Ljava/io/BufferedWriter;", "Lkotlin/Function1;", "", "", "action", "h", "(Ljava/io/Reader;Lkotlin/jvm/functions/Function1;)V", "", "k", "(Ljava/io/Reader;)Ljava/util/List;", "T", "Lkotlin/sequences/Sequence;", "block", "q", "(Ljava/io/Reader;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Ljava/io/StringReader;", "p", "(Ljava/lang/String;)Ljava/io/StringReader;", "i", "(Ljava/io/BufferedReader;)Lkotlin/sequences/Sequence;", "m", "(Ljava/io/Reader;)Ljava/lang/String;", "out", "", "f", "(Ljava/io/Reader;Ljava/io/Writer;I)J", "Ljava/net/URL;", "Ljava/nio/charset/Charset;", "charset", "n", "(Ljava/net/URL;Ljava/nio/charset/Charset;)Ljava/lang/String;", "", "j", "(Ljava/net/URL;)[B", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "TextStreamsKt")
@SourceDebugExtension({"SMAP\nReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReadWrite.kt\nkotlin/io/TextStreamsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,157:1\n57#1:158\n1#2:159\n1#2:162\n1321#3,2:160\n*S KotlinDebug\n*F\n+ 1 ReadWrite.kt\nkotlin/io/TextStreamsKt\n*L\n35#1:158\n35#1:159\n35#1:160,2\n*E\n"})
public final class TextStreamsKt {
    @InlineOnly
    private static final BufferedReader b(Reader reader, int i10) {
        Intrinsics.p(reader, "<this>");
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, i10);
    }

    @InlineOnly
    private static final BufferedWriter c(Writer writer, int i10) {
        Intrinsics.p(writer, "<this>");
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer, i10);
    }

    static /* synthetic */ BufferedReader d(Reader reader, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 8192;
        }
        Intrinsics.p(reader, "<this>");
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, i10);
    }

    static /* synthetic */ BufferedWriter e(Writer writer, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 8192;
        }
        Intrinsics.p(writer, "<this>");
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer, i10);
    }

    public static final long f(@l Reader reader, @l Writer out, int i10) throws IOException {
        Intrinsics.p(reader, "<this>");
        Intrinsics.p(out, "out");
        char[] cArr = new char[i10];
        int i11 = reader.read(cArr);
        long j10 = 0;
        while (i11 >= 0) {
            out.write(cArr, 0, i11);
            j10 += (long) i11;
            i11 = reader.read(cArr);
        }
        return j10;
    }

    public static /* synthetic */ long g(Reader reader, Writer writer, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 8192;
        }
        return f(reader, writer, i10);
    }

    public static final void h(@l Reader reader, @l Function1<? super String, Unit> action) throws IOException {
        Intrinsics.p(reader, "<this>");
        Intrinsics.p(action, "action");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            Iterator<String> it = i(bufferedReader).iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            Unit unit = Unit.f107790a;
            bufferedReader.close();
        } finally {
        }
    }

    @l
    public static final Sequence<String> i(@l BufferedReader bufferedReader) {
        Intrinsics.p(bufferedReader, "<this>");
        return SequencesKt.k(new LinesSequence(bufferedReader));
    }

    @l
    public static final byte[] j(@l URL url) throws IOException {
        Intrinsics.p(url, "<this>");
        InputStream inputStreamOpenStream = url.openStream();
        try {
            Intrinsics.m(inputStreamOpenStream);
            byte[] bArrP = ByteStreamsKt.p(inputStreamOpenStream);
            CloseableKt.a(inputStreamOpenStream, null);
            return bArrP;
        } finally {
        }
    }

    @l
    public static final List<String> k(@l Reader reader) throws IOException {
        Intrinsics.p(reader, "<this>");
        final ArrayList arrayList = new ArrayList();
        h(reader, new Function1() { // from class: kotlin.io.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextStreamsKt.l(arrayList, (String) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(ArrayList arrayList, String it) {
        Intrinsics.p(it, "it");
        arrayList.add(it);
        return Unit.f107790a;
    }

    @l
    public static final String m(@l Reader reader) {
        Intrinsics.p(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        g(reader, stringWriter, 0, 2, null);
        String string = stringWriter.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @InlineOnly
    private static final String n(URL url, Charset charset) {
        Intrinsics.p(url, "<this>");
        Intrinsics.p(charset, "charset");
        return new String(j(url), charset);
    }

    static /* synthetic */ String o(URL url, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(url, "<this>");
        Intrinsics.p(charset, "charset");
        return new String(j(url), charset);
    }

    @InlineOnly
    private static final StringReader p(String str) {
        Intrinsics.p(str, "<this>");
        return new StringReader(str);
    }

    public static final <T> T q(@l Reader reader, @l Function1<? super Sequence<String>, ? extends T> block) throws IOException {
        Intrinsics.p(reader, "<this>");
        Intrinsics.p(block, "block");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            T tInvoke = block.invoke(i(bufferedReader));
            bufferedReader.close();
            return tInvoke;
        } finally {
        }
    }
}