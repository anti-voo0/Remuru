package org.jsoup.helper;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import javax.xml.xpath.XPathFactoryConfigurationException;
import org.jsoup.internal.w;
import org.jsoup.nodes.b0;
import org.jsoup.nodes.f;
import org.jsoup.nodes.v;
import org.jsoup.select.Selector;
import org.jsoup.select.n;
import org.jsoup.select.o;
import org.w3c.dom.DOMException;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: compiled from: W3CDom.java */
/* JADX INFO: loaded from: classes7.dex */
public class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f116804c = "jsoupSource";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f116805d = "jsoupContextSource";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f116806e = "jsoupContextNode";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f116807f = "javax.xml.xpath.XPathFactory:jsoup";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final /* synthetic */ boolean f116808g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected DocumentBuilderFactory f116809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f116810b = true;

    /* JADX INFO: compiled from: W3CDom.java */
    protected static class a implements o {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f116811f = "undefined";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Document f116812a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Node f116814c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final org.jsoup.nodes.o f116816e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f116813b = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f.a.EnumC1285a f116815d = f.a.EnumC1285a.xml;

        public a(Document document) {
            this.f116812a = document;
            this.f116814c = document;
            this.f116816e = (org.jsoup.nodes.o) document.getUserData("jsoupContextSource");
        }

        private void f(Node node, v vVar) {
            node.setUserData("jsoupSource", vVar, null);
            this.f116814c.appendChild(node);
        }

        private void g(org.jsoup.nodes.o oVar, Element element) {
            for (org.jsoup.nodes.a aVar : oVar.n()) {
                try {
                    i(oVar, element, aVar, this.f116815d);
                } catch (DOMException unused) {
                    f.a.EnumC1285a enumC1285a = this.f116815d;
                    f.a.EnumC1285a enumC1285a2 = f.a.EnumC1285a.xml;
                    if (enumC1285a != enumC1285a2) {
                        i(oVar, element, aVar, enumC1285a2);
                    }
                }
            }
        }

        private void h(String str, String str2, org.jsoup.nodes.o oVar, Element element) {
            int iIndexOf;
            if (this.f116813b && str.isEmpty() && (iIndexOf = str2.indexOf(58)) != -1) {
                String strSubstring = str2.substring(0, iIndexOf);
                if (strSubstring.equals("xmlns")) {
                    return;
                }
                org.jsoup.nodes.f fVarC0 = oVar.C0();
                if (fVarC0 != null && (fVarC0.J4().d() instanceof org.jsoup.parser.m)) {
                    for (org.jsoup.nodes.o oVarH3 = oVar; oVarH3 != null; oVarH3 = oVarH3.h3()) {
                        String strL = oVarH3.l("xmlns:".concat(strSubstring));
                        if (!strL.isEmpty()) {
                            element.setAttributeNS(strL, str2, oVar.l(str2));
                            return;
                        }
                    }
                }
                element.setAttribute("xmlns:".concat(strSubstring), "undefined");
            }
        }

        private void i(org.jsoup.nodes.o oVar, Element element, org.jsoup.nodes.a aVar, f.a.EnumC1285a enumC1285a) throws DOMException {
            String strD = org.jsoup.nodes.a.d(aVar.getKey(), enumC1285a);
            if (strD != null) {
                String strS = aVar.s();
                if (!this.f116813b || strS.isEmpty()) {
                    element.setAttribute(strD, aVar.getValue());
                } else {
                    element.setAttributeNS(strS, strD, aVar.getValue());
                }
                h(strS, strD, oVar, element);
            }
        }

        @Override // org.jsoup.select.o
        public void a(v vVar, int i10) {
            if ((vVar instanceof org.jsoup.nodes.o) && (this.f116814c.getParentNode() instanceof Element)) {
                this.f116814c = this.f116814c.getParentNode();
            }
        }

        @Override // org.jsoup.select.o
        public void c(v vVar, int i10) {
            if (!(vVar instanceof org.jsoup.nodes.o)) {
                if (vVar instanceof b0) {
                    b0 b0Var = (b0) vVar;
                    f(this.f116812a.createTextNode(b0Var.n1()), b0Var);
                    return;
                } else if (vVar instanceof org.jsoup.nodes.d) {
                    org.jsoup.nodes.d dVar = (org.jsoup.nodes.d) vVar;
                    f(this.f116812a.createComment(dVar.n1()), dVar);
                    return;
                } else {
                    if (vVar instanceof org.jsoup.nodes.e) {
                        org.jsoup.nodes.e eVar = (org.jsoup.nodes.e) vVar;
                        f(this.f116812a.createTextNode(eVar.m1()), eVar);
                        return;
                    }
                    return;
                }
            }
            org.jsoup.nodes.o oVar = (org.jsoup.nodes.o) vVar;
            String strP = this.f116813b ? oVar.W3().p() : null;
            String strD = org.jsoup.nodes.a.d(oVar.X3(), f.a.EnumC1285a.xml);
            if (strP == null) {
                try {
                    if (strD.contains(":")) {
                        strP = "";
                    }
                } catch (DOMException unused) {
                    f(this.f116812a.createTextNode("<" + strD + ">"), oVar);
                    return;
                }
            }
            Element elementCreateElementNS = this.f116812a.createElementNS(strP, strD);
            g(oVar, elementCreateElementNS);
            f(elementCreateElementNS, oVar);
            if (oVar == this.f116816e) {
                this.f116812a.setUserData("jsoupContextNode", elementCreateElementNS, null);
            }
            this.f116814c = elementCreateElementNS;
        }
    }

    public l() {
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        this.f116809a = documentBuilderFactoryNewInstance;
        documentBuilderFactoryNewInstance.setNamespaceAware(true);
    }

    public static HashMap<String, String> a() {
        return k("html");
    }

    public static HashMap<String, String> b() {
        return k("xml");
    }

    public static String d(Document document, Map<String, String> map) {
        try {
            DOMSource dOMSource = new DOMSource(document);
            StringWriter stringWriter = new StringWriter();
            StreamResult streamResult = new StreamResult(stringWriter);
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            if (map != null) {
                transformerNewTransformer.setOutputProperties(n(map));
            }
            if (document.getDoctype() != null) {
                DocumentType doctype = document.getDoctype();
                if (!w.k(doctype.getPublicId())) {
                    transformerNewTransformer.setOutputProperty("doctype-public", doctype.getPublicId());
                }
                if (!w.k(doctype.getSystemId())) {
                    transformerNewTransformer.setOutputProperty("doctype-system", doctype.getSystemId());
                } else if (doctype.getName().equalsIgnoreCase("html") && w.k(doctype.getPublicId()) && w.k(doctype.getSystemId())) {
                    transformerNewTransformer.setOutputProperty("doctype-system", "about:legacy-compat");
                }
            }
            transformerNewTransformer.transform(dOMSource, streamResult);
            return stringWriter.toString();
        } catch (TransformerException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static Document f(org.jsoup.nodes.f fVar) {
        return new l().j(fVar);
    }

    private static HashMap<String, String> k(String str) {
        HashMap<String, String> map = new HashMap<>();
        map.put("method", str);
        return map;
    }

    static Properties n(Map<String, String> map) {
        Properties properties = new Properties();
        properties.putAll(map);
        return properties;
    }

    public String c(Document document) {
        return d(document, null);
    }

    public Node e(Document document) {
        return (Node) document.getUserData("jsoupContextNode");
    }

    public void g(org.jsoup.nodes.f fVar, Document document) {
        h(fVar, document);
    }

    public void h(org.jsoup.nodes.o oVar, Document document) {
        a aVar = new a(document);
        aVar.f116813b = this.f116810b;
        org.jsoup.nodes.f fVarC0 = oVar.C0();
        if (fVarC0 != null) {
            if (!w.k(fVarC0.D4())) {
                document.setDocumentURI(fVarC0.D4());
            }
            aVar.f116815d = fVarC0.E4().o();
        }
        if (oVar instanceof org.jsoup.nodes.f) {
            oVar = oVar.i2();
        }
        n.c(aVar, oVar);
    }

    public Document i(org.jsoup.nodes.f fVar) {
        return j(fVar);
    }

    public Document j(org.jsoup.nodes.o oVar) {
        k.q(oVar);
        try {
            DocumentBuilder documentBuilderNewDocumentBuilder = this.f116809a.newDocumentBuilder();
            DOMImplementation dOMImplementation = documentBuilderNewDocumentBuilder.getDOMImplementation();
            Document documentNewDocument = documentBuilderNewDocumentBuilder.newDocument();
            org.jsoup.nodes.f fVarC0 = oVar.C0();
            org.jsoup.nodes.g gVarW4 = fVarC0 != null ? fVarC0.w4() : null;
            if (gVarW4 != null) {
                try {
                    documentNewDocument.appendChild(dOMImplementation.createDocumentType(gVarW4.m1(), gVarW4.n1(), gVarW4.p1()));
                } catch (DOMException unused) {
                }
            }
            documentNewDocument.setXmlStandalone(true);
            documentNewDocument.setUserData("jsoupContextSource", oVar instanceof org.jsoup.nodes.f ? oVar.i2() : oVar, null);
            if (fVarC0 != null) {
                oVar = fVarC0;
            }
            h(oVar, documentNewDocument);
            return documentNewDocument;
        } catch (ParserConfigurationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public l l(boolean z10) {
        this.f116810b = z10;
        this.f116809a.setNamespaceAware(z10);
        return this;
    }

    public boolean m() {
        return this.f116810b;
    }

    public NodeList o(String str, Document document) {
        return p(str, document);
    }

    public NodeList p(String str, Node node) {
        k.p(str, "xpath");
        k.s(node, "contextNode");
        try {
            NodeList nodeList = (NodeList) (System.getProperty("javax.xml.xpath.XPathFactory:jsoup") != null ? XPathFactory.newInstance("jsoup") : XPathFactory.newInstance()).newXPath().compile(str).evaluate(node, XPathConstants.NODESET);
            k.q(nodeList);
            return nodeList;
        } catch (XPathExpressionException e10) {
            e = e10;
            throw new Selector.SelectorParseException(e, "Could not evaluate XPath query [%s]: %s", str, e.getMessage());
        } catch (XPathFactoryConfigurationException e11) {
            e = e11;
            throw new Selector.SelectorParseException(e, "Could not evaluate XPath query [%s]: %s", str, e.getMessage());
        }
    }

    public <T extends v> List<T> q(NodeList nodeList, Class<T> cls) {
        k.q(nodeList);
        k.q(cls);
        ArrayList arrayList = new ArrayList(nodeList.getLength());
        for (int i10 = 0; i10 < nodeList.getLength(); i10++) {
            Object userData = nodeList.item(i10).getUserData("jsoupSource");
            if (cls.isInstance(userData)) {
                arrayList.add(cls.cast(userData));
            }
        }
        return arrayList;
    }
}