package androidx.compose.ui.text;

import android.text.Editable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

/* JADX INFO: compiled from: Html.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0019\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\rJ7\u0010\u0018\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001a\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001f\u001a\u00020\t2\u000e\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b!\u0010\rJ\u0010\u0010\"\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\"\u0010\rJ0\u0010$\u001a\u00020\t2\u000e\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u00130\u00132\u000e\u0010#\u001a\n \u001d*\u0004\u0018\u00010\u00130\u0013H\u0096\u0001¢\u0006\u0004\b$\u0010%J \u0010&\u001a\u00020\t2\u000e\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u00130\u0013H\u0096\u0001¢\u0006\u0004\b&\u0010'J0\u0010+\u001a\u00020\t2\u000e\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010(0(2\u0006\u0010#\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b+\u0010,J0\u0010-\u001a\u00020\t2\u000e\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010(0(2\u0006\u0010#\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b-\u0010,J0\u0010.\u001a\u00020\t2\u000e\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u00130\u00132\u000e\u0010#\u001a\n \u001d*\u0004\u0018\u00010\u00130\u0013H\u0096\u0001¢\u0006\u0004\b.\u0010%J \u0010/\u001a\u00020\t2\u000e\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u00130\u0013H\u0096\u0001¢\u0006\u0004\b/\u0010'R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00100R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00101R\u0016\u00103\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u00102R\u0018\u00106\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00105¨\u00067"}, d2 = {"Landroidx/compose/ui/text/m;", "Lorg/xml/sax/ContentHandler;", "contentHandler", "Landroid/text/Editable;", "output", "<init>", "(Lorg/xml/sax/ContentHandler;Landroid/text/Editable;)V", "Lorg/xml/sax/Attributes;", "attributes", "", "c", "(Lorg/xml/sax/Attributes;)V", "b", "()V", "g", "f", "e", "d", "a", "", "uri", "localName", "qName", "atts", "startElement", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/xml/sax/Attributes;)V", "endElement", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lorg/xml/sax/Locator;", "kotlin.jvm.PlatformType", "p0", "setDocumentLocator", "(Lorg/xml/sax/Locator;)V", "startDocument", "endDocument", "p1", "startPrefixMapping", "(Ljava/lang/String;Ljava/lang/String;)V", "endPrefixMapping", "(Ljava/lang/String;)V", "", "", "p2", "characters", "([CII)V", "ignorableWhitespace", "processingInstruction", "skippedEntity", "Lorg/xml/sax/ContentHandler;", "Landroid/text/Editable;", "I", "bulletIndentation", "Landroidx/compose/ui/text/q;", "Landroidx/compose/ui/text/q;", "currentBulletSpan", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHtml.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Html.android.kt\nandroidx/compose/ui/text/AnnotationContentHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,378:1\n1#2:379\n3829#3:380\n4344#3,2:381\n35#4,5:383\n*S KotlinDebug\n*F\n+ 1 Html.android.kt\nandroidx/compose/ui/text/AnnotationContentHandler\n*L\n308#1:380\n308#1:381,2\n309#1:383,5\n*E\n"})
final class m implements ContentHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ContentHandler f36828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Editable f36829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f36830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private q f36831d;

    public m(@qd.l ContentHandler contentHandler, @qd.l Editable editable) {
        this.f36828a = contentHandler;
        this.f36829b = editable;
    }

    private final void a() {
        q qVar = this.f36831d;
        if (qVar != null) {
            this.f36829b.setSpan(qVar, qVar.h(), this.f36829b.length(), 33);
        }
        this.f36831d = null;
    }

    private final void b() {
        Editable editable = this.f36829b;
        Object[] spans = editable.getSpans(0, editable.length(), n.class);
        ArrayList arrayList = new ArrayList();
        for (Object obj : spans) {
            if (this.f36829b.getSpanFlags((n) obj) == 17) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            n nVar = (n) arrayList.get(i10);
            int spanStart = this.f36829b.getSpanStart(nVar);
            int length = this.f36829b.length();
            this.f36829b.removeSpan(nVar);
            if (spanStart != length) {
                this.f36829b.setSpan(nVar, spanStart, length, 33);
            }
        }
    }

    private final void c(Attributes attributes) {
        int length = attributes.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            String localName = attributes.getLocalName(i10);
            if (localName == null) {
                localName = "";
            }
            String value = attributes.getValue(i10);
            String str = value != null ? value : "";
            if (localName.length() > 0 && str.length() > 0) {
                int length2 = this.f36829b.length();
                this.f36829b.setSpan(new n(localName, str), length2, length2, 17);
            }
        }
    }

    private final void d() {
        a();
    }

    private final void e() {
        a();
        p.f36884h.getClass();
        this.f36831d = new q(p.f36889m, this.f36830c, this.f36829b.length());
    }

    private final void f() {
        a();
        this.f36830c--;
    }

    private final void g() {
        a();
        this.f36830c++;
    }

    @Override // org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i10, int i11) throws SAXException {
        this.f36828a.characters(cArr, i10, i11);
    }

    @Override // org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
        this.f36828a.endDocument();
    }

    @Override // org.xml.sax.ContentHandler
    public void endElement(@qd.m String str, @qd.m String str2, @qd.m String str3) throws SAXException {
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode != -1555043537) {
                if (iHashCode != 3453) {
                    if (iHashCode == 3735 && str2.equals("ul")) {
                        f();
                        return;
                    }
                } else if (str2.equals("li")) {
                    a();
                    return;
                }
            } else if (str2.equals("annotation")) {
                b();
                return;
            }
        }
        this.f36828a.endElement(str, str2, str3);
    }

    @Override // org.xml.sax.ContentHandler
    public void endPrefixMapping(String str) throws SAXException {
        this.f36828a.endPrefixMapping(str);
    }

    @Override // org.xml.sax.ContentHandler
    public void ignorableWhitespace(char[] cArr, int i10, int i11) throws SAXException {
        this.f36828a.ignorableWhitespace(cArr, i10, i11);
    }

    @Override // org.xml.sax.ContentHandler
    public void processingInstruction(String str, String str2) throws SAXException {
        this.f36828a.processingInstruction(str, str2);
    }

    @Override // org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator locator) {
        this.f36828a.setDocumentLocator(locator);
    }

    @Override // org.xml.sax.ContentHandler
    public void skippedEntity(String str) throws SAXException {
        this.f36828a.skippedEntity(str);
    }

    @Override // org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        this.f36828a.startDocument();
    }

    @Override // org.xml.sax.ContentHandler
    public void startElement(@qd.m String str, @qd.m String str2, @qd.m String str3, @qd.m Attributes attributes) throws SAXException {
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode != -1555043537) {
                if (iHashCode != 3453) {
                    if (iHashCode == 3735 && str2.equals("ul")) {
                        g();
                        return;
                    }
                } else if (str2.equals("li")) {
                    e();
                    return;
                }
            } else if (str2.equals("annotation")) {
                if (attributes != null) {
                    c(attributes);
                    return;
                }
                return;
            }
        }
        this.f36828a.startElement(str, str2, str3, attributes);
    }

    @Override // org.xml.sax.ContentHandler
    public void startPrefixMapping(String str, String str2) throws SAXException {
        this.f36828a.startPrefixMapping(str, str2);
    }
}