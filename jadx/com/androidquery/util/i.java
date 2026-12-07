package com.androidquery.util;

import android.util.Xml;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: XmlDom.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Element f72951a;

    public i(Element element) {
        this.f72951a = element;
    }

    private static i f(Node node, String str, String str2, String str3) {
        if (node.getNodeType() != 1) {
            return null;
        }
        Element element = (Element) node;
        if ((str == null || str.equals(element.getTagName())) && ((str2 == null || element.hasAttribute(str2)) && (str3 == null || str3.equals(element.getAttribute(str2))))) {
            return new i(element);
        }
        return null;
    }

    private static List<i> g(NodeList nodeList, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < nodeList.getLength(); i10++) {
            i iVarF = f(nodeList.item(i10), str, str2, str3);
            if (iVarF != null) {
                arrayList.add(iVarF);
            }
        }
        return arrayList;
    }

    private String i(Element element, int i10) {
        String str;
        try {
            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
            StringWriter stringWriter = new StringWriter();
            xmlSerializerNewSerializer.setOutput(stringWriter);
            xmlSerializerNewSerializer.startDocument("utf-8", null);
            if (i10 > 0) {
                char[] cArr = new char[i10];
                Arrays.fill(cArr, StringUtil.SPACE);
                str = new String(cArr);
            } else {
                str = null;
            }
            j(this.f72951a, xmlSerializerNewSerializer, 0, str);
            xmlSerializerNewSerializer.endDocument();
            return stringWriter.toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private void j(Element element, XmlSerializer xmlSerializer, int i10, String str) throws Exception {
        String tagName = element.getTagName();
        s(xmlSerializer, i10, str);
        xmlSerializer.startTag("", tagName);
        if (element.hasAttributes()) {
            NamedNodeMap attributes = element.getAttributes();
            for (int i11 = 0; i11 < attributes.getLength(); i11++) {
                Attr attr = (Attr) attributes.item(i11);
                xmlSerializer.attribute("", attr.getName(), attr.getValue());
            }
        }
        if (element.hasChildNodes()) {
            NodeList childNodes = element.getChildNodes();
            int i12 = 0;
            for (int i13 = 0; i13 < childNodes.getLength(); i13++) {
                Node nodeItem = childNodes.item(i13);
                short nodeType = nodeItem.getNodeType();
                if (nodeType == 1) {
                    j((Element) nodeItem, xmlSerializer, i10 + 1, str);
                    i12++;
                } else if (nodeType == 3) {
                    xmlSerializer.text(q(nodeItem));
                } else if (nodeType == 4) {
                    xmlSerializer.cdsect(q(nodeItem));
                }
            }
            if (i12 > 0) {
                s(xmlSerializer, i10, str);
            }
        }
        xmlSerializer.endTag("", tagName);
    }

    private String q(Node node) {
        String nodeValue;
        short nodeType = node.getNodeType();
        if (nodeType != 3) {
            nodeValue = nodeType != 4 ? null : node.getNodeValue();
        } else {
            nodeValue = node.getNodeValue();
            if (nodeValue != null) {
                nodeValue = nodeValue.trim();
            }
        }
        return nodeValue == null ? "" : nodeValue;
    }

    private void s(XmlSerializer xmlSerializer, int i10, String str) throws Exception {
        if (str != null) {
            xmlSerializer.text("\n");
            for (int i11 = 0; i11 < i10; i11++) {
                xmlSerializer.text(str);
            }
        }
    }

    public String a(String str) {
        return this.f72951a.getAttribute(str);
    }

    public i b(String str) {
        return c(str, null, null);
    }

    public i c(String str, String str2, String str3) {
        ArrayList arrayList = (ArrayList) e(str, str2, str3);
        if (arrayList.size() == 0) {
            return null;
        }
        return (i) arrayList.get(0);
    }

    public List<i> d(String str) {
        return e(str, null, null);
    }

    public List<i> e(String str, String str2, String str3) {
        return g(this.f72951a.getChildNodes(), str, str2, str3);
    }

    public Element h() {
        return this.f72951a;
    }

    public i k(String str) {
        NodeList elementsByTagName = this.f72951a.getElementsByTagName(str);
        if (elementsByTagName == null || elementsByTagName.getLength() <= 0) {
            return null;
        }
        return new i((Element) elementsByTagName.item(0));
    }

    public i l(String str, String str2, String str3) {
        ArrayList arrayList = (ArrayList) n(str, str2, str3);
        if (arrayList.size() == 0) {
            return null;
        }
        return (i) arrayList.get(0);
    }

    public List<i> m(String str) {
        return n(str, null, null);
    }

    public List<i> n(String str, String str2, String str3) {
        return g(this.f72951a.getElementsByTagName(str), null, str2, str3);
    }

    public String o() {
        NodeList childNodes = this.f72951a.getChildNodes();
        if (childNodes.getLength() == 1) {
            return childNodes.item(0).getNodeValue();
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < childNodes.getLength(); i10++) {
            sb2.append(q(childNodes.item(i10)));
        }
        return sb2.toString();
    }

    public String p(String str) {
        i iVarB = b(str);
        if (iVarB == null) {
            return null;
        }
        return iVarB.o();
    }

    public String r(int i10) {
        return i(this.f72951a, i10);
    }

    public String toString() {
        return r(0);
    }

    public i(String str) throws SAXException {
        this(str.getBytes());
    }

    public i(byte[] bArr) throws SAXException {
        this(new ByteArrayInputStream(bArr));
    }

    public i(InputStream inputStream) throws SAXException {
        try {
            this.f72951a = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(inputStream).getDocumentElement();
        } catch (IOException e10) {
            throw new SAXException(e10);
        } catch (ParserConfigurationException unused) {
        }
    }
}