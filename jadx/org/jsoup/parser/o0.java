package org.jsoup.parser;

import org.jsoup.nodes.f;
import org.jsoup.parser.j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TokeniserState.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class o0 {
    private static final char eof = 65535;
    static final char nullChar = 0;
    public static final o0 Data = new k("Data", 0);
    public static final o0 CharacterReferenceInData = new o0("CharacterReferenceInData", 1) { // from class: org.jsoup.parser.o0.v
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            o0.k(n0Var, o0.Data);
        }
    };
    public static final o0 Rcdata = new o0("Rcdata", 2) { // from class: org.jsoup.parser.o0.g0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cW = lVar.W();
            if (cW == 0) {
                n0Var.v(this);
                lVar.k();
                n0Var.l(o0.replacementChar);
            } else {
                if (cW == '&') {
                    n0Var.a(o0.CharacterReferenceInRcdata);
                    return;
                }
                if (cW == '<') {
                    n0Var.a(o0.RcdataLessthanSign);
                } else if (cW != 65535) {
                    n0Var.m(lVar.x());
                } else {
                    n0Var.n(new j0.f());
                }
            }
        }
    };
    public static final o0 CharacterReferenceInRcdata = new o0("CharacterReferenceInRcdata", 3) { // from class: org.jsoup.parser.o0.r0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            o0.k(n0Var, o0.Rcdata);
        }
    };
    public static final o0 Rawtext = new o0("Rawtext", 4) { // from class: org.jsoup.parser.o0.c1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            o0.m(n0Var, lVar, this, o0.RawtextLessthanSign);
        }
    };
    public static final o0 ScriptData = new o0("ScriptData", 5) { // from class: org.jsoup.parser.o0.m1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            o0.m(n0Var, lVar, this, o0.ScriptDataLessthanSign);
        }
    };
    public static final o0 PLAINTEXT = new o0("PLAINTEXT", 6) { // from class: org.jsoup.parser.o0.n1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cW = lVar.W();
            if (cW == 0) {
                n0Var.v(this);
                lVar.k();
                n0Var.l(o0.replacementChar);
            } else if (cW != 65535) {
                n0Var.m(lVar.N((char) 0));
            } else {
                n0Var.n(new j0.f());
            }
        }
    };
    public static final o0 TagOpen = new o0("TagOpen", 7) { // from class: org.jsoup.parser.o0.o1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cW = lVar.W();
            if (cW == '!') {
                n0Var.a(o0.MarkupDeclarationOpen);
                return;
            }
            if (cW == '/') {
                n0Var.a(o0.EndTagOpen);
                return;
            }
            if (cW == '?') {
                if (n0Var.f117099g == f.a.EnumC1285a.xml) {
                    n0Var.a(o0.MarkupProcessingOpen);
                    return;
                } else {
                    n0Var.f();
                    n0Var.y(o0.BogusComment);
                    return;
                }
            }
            if (lVar.q0()) {
                n0Var.i(true);
                n0Var.y(o0.TagName);
            } else {
                n0Var.v(this);
                n0Var.l('<');
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 EndTagOpen = new o0("EndTagOpen", 8) { // from class: org.jsoup.parser.o0.p1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (lVar.a0()) {
                n0Var.s(this);
                n0Var.m("</");
                n0Var.y(o0.Data);
            } else if (lVar.q0()) {
                n0Var.i(false);
                n0Var.y(o0.TagName);
            } else if (lVar.m0('>')) {
                n0Var.v(this);
                n0Var.a(o0.Data);
            } else {
                n0Var.v(this);
                n0Var.f();
                n0Var.f117105m.t('/');
                n0Var.y(o0.BogusComment);
            }
        }
    };
    public static final o0 TagName = new o0("TagName", 9) { // from class: org.jsoup.parser.o0.a
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            n0Var.f117102j.z(lVar.L());
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.f117102j.z(o0.replacementStr);
                return;
            }
            if (cU != ' ') {
                if (cU == '/') {
                    n0Var.y(o0.SelfClosingStartTag);
                    return;
                }
                if (cU == '>') {
                    n0Var.r();
                    n0Var.y(o0.Data);
                    return;
                } else if (cU == 65535) {
                    n0Var.s(this);
                    n0Var.y(o0.Data);
                    return;
                } else if (cU != '\t' && cU != '\n' && cU != '\f' && cU != '\r') {
                    n0Var.f117102j.y(cU);
                    return;
                }
            }
            n0Var.y(o0.BeforeAttributeName);
        }
    };
    public static final o0 RcdataLessthanSign = new o0("RcdataLessthanSign", 10) { // from class: org.jsoup.parser.o0.b
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (lVar.m0('/')) {
                n0Var.j();
                n0Var.a(o0.RCDATAEndTagOpen);
                return;
            }
            if (!lVar.R0() || !lVar.q0() || n0Var.b() == null || lVar.V(n0Var.c())) {
                n0Var.l('<');
                n0Var.y(o0.Rcdata);
                return;
            }
            j0.i iVarI = n0Var.i(false);
            iVarI.H(n0Var.b());
            n0Var.f117102j = iVarI;
            n0Var.r();
            n0Var.y(o0.TagOpen);
        }
    };
    public static final o0 RCDATAEndTagOpen = new o0("RCDATAEndTagOpen", 11) { // from class: org.jsoup.parser.o0.c
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (!lVar.q0()) {
                n0Var.m("</");
                n0Var.y(o0.Rcdata);
            } else {
                n0Var.i(false);
                n0Var.f117102j.y(lVar.W());
                n0Var.f117098f.a(lVar.W());
                n0Var.a(o0.RCDATAEndTagName);
            }
        }
    };
    public static final o0 RCDATAEndTagName = new o0("RCDATAEndTagName", 12) { // from class: org.jsoup.parser.o0.d
        private void n(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            n0Var.m("</");
            n0Var.m(n0Var.f117098f.h());
            lVar.W0();
            n0Var.y(o0.Rcdata);
        }

        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (lVar.q0()) {
                String strL = lVar.L();
                n0Var.f117102j.z(strL);
                n0Var.f117098f.b(strL);
                return;
            }
            char cU = lVar.u();
            if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r' || cU == ' ') {
                if (n0Var.w()) {
                    n0Var.y(o0.BeforeAttributeName);
                    return;
                } else {
                    n(n0Var, lVar);
                    return;
                }
            }
            if (cU == '/') {
                if (n0Var.w()) {
                    n0Var.y(o0.SelfClosingStartTag);
                    return;
                } else {
                    n(n0Var, lVar);
                    return;
                }
            }
            if (cU != '>') {
                n(n0Var, lVar);
            } else if (!n0Var.w()) {
                n(n0Var, lVar);
            } else {
                n0Var.r();
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 RawtextLessthanSign = new o0("RawtextLessthanSign", 13) { // from class: org.jsoup.parser.o0.e
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (lVar.m0('/')) {
                n0Var.j();
                n0Var.a(o0.RawtextEndTagOpen);
            } else {
                n0Var.l('<');
                n0Var.y(o0.Rawtext);
            }
        }
    };
    public static final o0 RawtextEndTagOpen = new o0("RawtextEndTagOpen", 14) { // from class: org.jsoup.parser.o0.f
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            o0.l(n0Var, lVar, o0.RawtextEndTagName, o0.Rawtext);
        }
    };
    public static final o0 RawtextEndTagName = new o0("RawtextEndTagName", 15) { // from class: org.jsoup.parser.o0.g
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            o0.i(n0Var, lVar, o0.Rawtext);
        }
    };
    public static final o0 ScriptDataLessthanSign = new o0("ScriptDataLessthanSign", 16) { // from class: org.jsoup.parser.o0.h
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == '!') {
                n0Var.m("<!");
                n0Var.y(o0.ScriptDataEscapeStart);
                return;
            }
            if (cU == '/') {
                n0Var.j();
                n0Var.y(o0.ScriptDataEndTagOpen);
            } else if (cU != 65535) {
                n0Var.l('<');
                lVar.W0();
                n0Var.y(o0.ScriptData);
            } else {
                n0Var.l('<');
                n0Var.s(this);
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 ScriptDataEndTagOpen = new o0("ScriptDataEndTagOpen", 17) { // from class: org.jsoup.parser.o0.i
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            o0.l(n0Var, lVar, o0.ScriptDataEndTagName, o0.ScriptData);
        }
    };
    public static final o0 ScriptDataEndTagName = new o0("ScriptDataEndTagName", 18) { // from class: org.jsoup.parser.o0.j
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            o0.i(n0Var, lVar, o0.ScriptData);
        }
    };
    public static final o0 ScriptDataEscapeStart = new o0("ScriptDataEscapeStart", 19) { // from class: org.jsoup.parser.o0.l
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (!lVar.m0(org.objectweb.asm.signature.b.f117578c)) {
                n0Var.y(o0.ScriptData);
            } else {
                n0Var.l(org.objectweb.asm.signature.b.f117578c);
                n0Var.a(o0.ScriptDataEscapeStartDash);
            }
        }
    };
    public static final o0 ScriptDataEscapeStartDash = new o0("ScriptDataEscapeStartDash", 20) { // from class: org.jsoup.parser.o0.m
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (!lVar.m0(org.objectweb.asm.signature.b.f117578c)) {
                n0Var.y(o0.ScriptData);
            } else {
                n0Var.l(org.objectweb.asm.signature.b.f117578c);
                n0Var.a(o0.ScriptDataEscapedDashDash);
            }
        }
    };
    public static final o0 ScriptDataEscaped = new o0("ScriptDataEscaped", 21) { // from class: org.jsoup.parser.o0.n
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (lVar.a0()) {
                n0Var.s(this);
                n0Var.y(o0.Data);
                return;
            }
            char cW = lVar.W();
            if (cW == 0) {
                n0Var.v(this);
                lVar.k();
                n0Var.l(o0.replacementChar);
            } else if (cW == '-') {
                n0Var.l(org.objectweb.asm.signature.b.f117578c);
                n0Var.a(o0.ScriptDataEscapedDash);
            } else if (cW != '<') {
                n0Var.m(lVar.Q(org.objectweb.asm.signature.b.f117578c, '<', 0));
            } else {
                n0Var.a(o0.ScriptDataEscapedLessthanSign);
            }
        }
    };
    public static final o0 ScriptDataEscapedDash = new o0("ScriptDataEscapedDash", 22) { // from class: org.jsoup.parser.o0.o
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (lVar.a0()) {
                n0Var.s(this);
                n0Var.y(o0.Data);
                return;
            }
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.l(o0.replacementChar);
                n0Var.y(o0.ScriptDataEscaped);
            } else if (cU == '-') {
                n0Var.l(cU);
                n0Var.y(o0.ScriptDataEscapedDashDash);
            } else if (cU == '<') {
                n0Var.y(o0.ScriptDataEscapedLessthanSign);
            } else {
                n0Var.l(cU);
                n0Var.y(o0.ScriptDataEscaped);
            }
        }
    };
    public static final o0 ScriptDataEscapedDashDash = new o0("ScriptDataEscapedDashDash", 23) { // from class: org.jsoup.parser.o0.p
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (lVar.a0()) {
                n0Var.s(this);
                n0Var.y(o0.Data);
                return;
            }
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.l(o0.replacementChar);
                n0Var.y(o0.ScriptDataEscaped);
            } else {
                if (cU == '-') {
                    n0Var.l(cU);
                    return;
                }
                if (cU == '<') {
                    n0Var.y(o0.ScriptDataEscapedLessthanSign);
                } else if (cU != '>') {
                    n0Var.l(cU);
                    n0Var.y(o0.ScriptDataEscaped);
                } else {
                    n0Var.l(cU);
                    n0Var.y(o0.ScriptData);
                }
            }
        }
    };
    public static final o0 ScriptDataEscapedLessthanSign = new o0("ScriptDataEscapedLessthanSign", 24) { // from class: org.jsoup.parser.o0.q
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (lVar.q0()) {
                n0Var.j();
                n0Var.f117098f.a(lVar.W());
                n0Var.l('<');
                n0Var.l(lVar.W());
                n0Var.a(o0.ScriptDataDoubleEscapeStart);
                return;
            }
            if (lVar.m0('/')) {
                n0Var.j();
                n0Var.a(o0.ScriptDataEscapedEndTagOpen);
            } else {
                n0Var.l('<');
                n0Var.y(o0.ScriptDataEscaped);
            }
        }
    };
    public static final o0 ScriptDataEscapedEndTagOpen = new o0("ScriptDataEscapedEndTagOpen", 25) { // from class: org.jsoup.parser.o0.r
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (!lVar.q0()) {
                n0Var.m("</");
                n0Var.y(o0.ScriptDataEscaped);
            } else {
                n0Var.i(false);
                n0Var.f117102j.y(lVar.W());
                n0Var.f117098f.a(lVar.W());
                n0Var.a(o0.ScriptDataEscapedEndTagName);
            }
        }
    };
    public static final o0 ScriptDataEscapedEndTagName = new o0("ScriptDataEscapedEndTagName", 26) { // from class: org.jsoup.parser.o0.s
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            o0.i(n0Var, lVar, o0.ScriptDataEscaped);
        }
    };
    public static final o0 ScriptDataDoubleEscapeStart = new o0("ScriptDataDoubleEscapeStart", 27) { // from class: org.jsoup.parser.o0.t
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            o0.h(n0Var, lVar, o0.ScriptDataDoubleEscaped, o0.ScriptDataEscaped);
        }
    };
    public static final o0 ScriptDataDoubleEscaped = new o0("ScriptDataDoubleEscaped", 28) { // from class: org.jsoup.parser.o0.u
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cW = lVar.W();
            if (cW == 0) {
                n0Var.v(this);
                lVar.k();
                n0Var.l(o0.replacementChar);
            } else if (cW == '-') {
                n0Var.l(cW);
                n0Var.a(o0.ScriptDataDoubleEscapedDash);
            } else if (cW == '<') {
                n0Var.l(cW);
                n0Var.a(o0.ScriptDataDoubleEscapedLessthanSign);
            } else if (cW != 65535) {
                n0Var.m(lVar.Q(org.objectweb.asm.signature.b.f117578c, '<', 0));
            } else {
                n0Var.s(this);
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 ScriptDataDoubleEscapedDash = new o0("ScriptDataDoubleEscapedDash", 29) { // from class: org.jsoup.parser.o0.w
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.l(o0.replacementChar);
                n0Var.y(o0.ScriptDataDoubleEscaped);
            } else if (cU == '-') {
                n0Var.l(cU);
                n0Var.y(o0.ScriptDataDoubleEscapedDashDash);
            } else if (cU == '<') {
                n0Var.l(cU);
                n0Var.y(o0.ScriptDataDoubleEscapedLessthanSign);
            } else if (cU != 65535) {
                n0Var.l(cU);
                n0Var.y(o0.ScriptDataDoubleEscaped);
            } else {
                n0Var.s(this);
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 ScriptDataDoubleEscapedDashDash = new o0("ScriptDataDoubleEscapedDashDash", 30) { // from class: org.jsoup.parser.o0.x
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.l(o0.replacementChar);
                n0Var.y(o0.ScriptDataDoubleEscaped);
                return;
            }
            if (cU == '-') {
                n0Var.l(cU);
                return;
            }
            if (cU == '<') {
                n0Var.l(cU);
                n0Var.y(o0.ScriptDataDoubleEscapedLessthanSign);
            } else if (cU == '>') {
                n0Var.l(cU);
                n0Var.y(o0.ScriptData);
            } else if (cU != 65535) {
                n0Var.l(cU);
                n0Var.y(o0.ScriptDataDoubleEscaped);
            } else {
                n0Var.s(this);
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 ScriptDataDoubleEscapedLessthanSign = new o0("ScriptDataDoubleEscapedLessthanSign", 31) { // from class: org.jsoup.parser.o0.y
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (!lVar.m0('/')) {
                n0Var.y(o0.ScriptDataDoubleEscaped);
                return;
            }
            n0Var.l('/');
            n0Var.j();
            n0Var.a(o0.ScriptDataDoubleEscapeEnd);
        }
    };
    public static final o0 ScriptDataDoubleEscapeEnd = new o0("ScriptDataDoubleEscapeEnd", 32) { // from class: org.jsoup.parser.o0.z
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            o0.h(n0Var, lVar, o0.ScriptDataEscaped, o0.ScriptDataDoubleEscaped);
        }
    };
    public static final o0 BeforeAttributeName = new o0("BeforeAttributeName", 33) { // from class: org.jsoup.parser.o0.a0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == 0) {
                lVar.W0();
                n0Var.v(this);
                n0Var.f117102j.I();
                n0Var.y(o0.AttributeName);
                return;
            }
            if (cU != ' ') {
                if (cU != '\"' && cU != '\'') {
                    if (cU == '/') {
                        n0Var.y(o0.SelfClosingStartTag);
                        return;
                    }
                    if (cU == 65535) {
                        n0Var.s(this);
                        n0Var.y(o0.Data);
                        return;
                    }
                    if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r') {
                        return;
                    }
                    switch (cU) {
                        case '>':
                            n0Var.r();
                            n0Var.y(o0.Data);
                            return;
                        case '?':
                            if (n0Var.f117102j instanceof j0.k) {
                                return;
                            }
                            break;
                    }
                    n0Var.f117102j.I();
                    lVar.W0();
                    n0Var.y(o0.AttributeName);
                    return;
                }
                n0Var.v(this);
                n0Var.f117102j.I();
                n0Var.f117102j.t(cU, lVar.H0() - 1, lVar.H0());
                n0Var.y(o0.AttributeName);
            }
        }
    };
    public static final o0 AttributeName = new o0("AttributeName", 34) { // from class: org.jsoup.parser.o0.b0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            int iH0 = lVar.H0();
            n0Var.f117102j.u(lVar.R(o0.attributeNameCharsSorted), iH0, lVar.H0());
            int iH02 = lVar.H0();
            char cU = lVar.u();
            if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r' || cU == ' ') {
                n0Var.y(o0.AfterAttributeName);
                return;
            }
            if (cU != '\"' && cU != '\'') {
                if (cU == '/') {
                    n0Var.y(o0.SelfClosingStartTag);
                    return;
                }
                if (cU == 65535) {
                    n0Var.s(this);
                    n0Var.y(o0.Data);
                    return;
                }
                switch (cU) {
                    case '=':
                        n0Var.y(o0.BeforeAttributeValue);
                        return;
                    case '>':
                        n0Var.r();
                        n0Var.y(o0.Data);
                        return;
                    case '?':
                        if (n0Var.f117099g == f.a.EnumC1285a.xml && (n0Var.f117102j instanceof j0.k)) {
                            n0Var.y(o0.AfterAttributeName);
                            return;
                        }
                        break;
                }
                n0Var.f117102j.t(cU, iH02, lVar.H0());
                return;
            }
            n0Var.v(this);
            n0Var.f117102j.t(cU, iH02, lVar.H0());
        }
    };
    public static final o0 AfterAttributeName = new o0("AfterAttributeName", 35) { // from class: org.jsoup.parser.o0.c0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.f117102j.t(o0.replacementChar, lVar.H0() - 1, lVar.H0());
                n0Var.y(o0.AttributeName);
                return;
            }
            if (cU != ' ') {
                if (cU != '\"' && cU != '\'') {
                    if (cU == '/') {
                        n0Var.y(o0.SelfClosingStartTag);
                        return;
                    }
                    if (cU == 65535) {
                        n0Var.s(this);
                        n0Var.y(o0.Data);
                        return;
                    }
                    if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r') {
                        return;
                    }
                    switch (cU) {
                        case '<':
                            break;
                        case '=':
                            n0Var.y(o0.BeforeAttributeValue);
                            break;
                        case '>':
                            n0Var.r();
                            n0Var.y(o0.Data);
                            break;
                        default:
                            n0Var.f117102j.I();
                            lVar.W0();
                            n0Var.y(o0.AttributeName);
                            break;
                    }
                    return;
                }
                n0Var.v(this);
                n0Var.f117102j.I();
                n0Var.f117102j.t(cU, lVar.H0() - 1, lVar.H0());
                n0Var.y(o0.AttributeName);
            }
        }
    };
    public static final o0 BeforeAttributeValue = new o0("BeforeAttributeValue", 36) { // from class: org.jsoup.parser.o0.d0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.f117102j.v(o0.replacementChar, lVar.H0() - 1, lVar.H0());
                n0Var.y(o0.AttributeValue_unquoted);
                return;
            }
            if (cU != ' ') {
                if (cU == '\"') {
                    n0Var.y(o0.AttributeValue_doubleQuoted);
                    return;
                }
                if (cU != '`') {
                    if (cU == 65535) {
                        n0Var.s(this);
                        n0Var.r();
                        n0Var.y(o0.Data);
                        return;
                    }
                    if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r') {
                        return;
                    }
                    if (cU == '&') {
                        lVar.W0();
                        n0Var.y(o0.AttributeValue_unquoted);
                        return;
                    }
                    if (cU == '\'') {
                        n0Var.y(o0.AttributeValue_singleQuoted);
                        return;
                    }
                    switch (cU) {
                        case '<':
                        case '=':
                            break;
                        case '>':
                            n0Var.v(this);
                            n0Var.r();
                            n0Var.y(o0.Data);
                            break;
                        default:
                            lVar.W0();
                            n0Var.y(o0.AttributeValue_unquoted);
                            break;
                    }
                    return;
                }
                n0Var.v(this);
                n0Var.f117102j.v(cU, lVar.H0() - 1, lVar.H0());
                n0Var.y(o0.AttributeValue_unquoted);
            }
        }
    };
    public static final o0 AttributeValue_doubleQuoted = new o0("AttributeValue_doubleQuoted", 37) { // from class: org.jsoup.parser.o0.e0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            int iH0 = lVar.H0();
            String strV = lVar.v(false);
            if (strV.length() > 0) {
                n0Var.f117102j.w(strV, iH0, lVar.H0());
            } else {
                n0Var.f117102j.M();
            }
            int iH02 = lVar.H0();
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.f117102j.v(o0.replacementChar, iH02, lVar.H0());
                return;
            }
            if (cU == '\"') {
                n0Var.y(o0.AfterAttributeValue_quoted);
                return;
            }
            if (cU != '&') {
                if (cU != 65535) {
                    n0Var.f117102j.v(cU, iH02, lVar.H0());
                    return;
                } else {
                    n0Var.s(this);
                    n0Var.y(o0.Data);
                    return;
                }
            }
            int[] iArrE = n0Var.e('\"', true);
            if (iArrE != null) {
                n0Var.f117102j.x(iArrE, iH02, lVar.H0());
            } else {
                n0Var.f117102j.v('&', iH02, lVar.H0());
            }
        }
    };
    public static final o0 AttributeValue_singleQuoted = new o0("AttributeValue_singleQuoted", 38) { // from class: org.jsoup.parser.o0.f0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            int iH0 = lVar.H0();
            String strV = lVar.v(true);
            if (strV.length() > 0) {
                n0Var.f117102j.w(strV, iH0, lVar.H0());
            } else {
                n0Var.f117102j.M();
            }
            int iH02 = lVar.H0();
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.f117102j.v(o0.replacementChar, iH02, lVar.H0());
                return;
            }
            if (cU == 65535) {
                n0Var.s(this);
                n0Var.y(o0.Data);
                return;
            }
            if (cU != '&') {
                if (cU != '\'') {
                    n0Var.f117102j.v(cU, iH02, lVar.H0());
                    return;
                } else {
                    n0Var.y(o0.AfterAttributeValue_quoted);
                    return;
                }
            }
            int[] iArrE = n0Var.e('\'', true);
            if (iArrE != null) {
                n0Var.f117102j.x(iArrE, iH02, lVar.H0());
            } else {
                n0Var.f117102j.v('&', iH02, lVar.H0());
            }
        }
    };
    public static final o0 AttributeValue_unquoted = new o0("AttributeValue_unquoted", 39) { // from class: org.jsoup.parser.o0.h0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            int iH0 = lVar.H0();
            String strR = lVar.R(o0.attributeValueUnquoted);
            if (strR.length() > 0) {
                n0Var.f117102j.w(strR, iH0, lVar.H0());
            }
            int iH02 = lVar.H0();
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.f117102j.v(o0.replacementChar, iH02, lVar.H0());
                return;
            }
            if (cU != ' ') {
                if (cU != '\"' && cU != '`') {
                    if (cU == 65535) {
                        n0Var.s(this);
                        n0Var.y(o0.Data);
                        return;
                    }
                    if (cU != '\t' && cU != '\n' && cU != '\f' && cU != '\r') {
                        if (cU == '&') {
                            int[] iArrE = n0Var.e('>', true);
                            if (iArrE != null) {
                                n0Var.f117102j.x(iArrE, iH02, lVar.H0());
                                return;
                            } else {
                                n0Var.f117102j.v('&', iH02, lVar.H0());
                                return;
                            }
                        }
                        if (cU != '\'') {
                            switch (cU) {
                                case '<':
                                case '=':
                                    break;
                                case '>':
                                    n0Var.r();
                                    n0Var.y(o0.Data);
                                    break;
                                default:
                                    n0Var.f117102j.v(cU, iH02, lVar.H0());
                                    break;
                            }
                            return;
                        }
                    }
                }
                n0Var.v(this);
                n0Var.f117102j.v(cU, iH02, lVar.H0());
                return;
            }
            n0Var.y(o0.BeforeAttributeName);
        }
    };
    public static final o0 AfterAttributeValue_quoted = new o0("AfterAttributeValue_quoted", 40) { // from class: org.jsoup.parser.o0.i0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r' || cU == ' ') {
                n0Var.y(o0.BeforeAttributeName);
                return;
            }
            if (cU == '/') {
                n0Var.y(o0.SelfClosingStartTag);
                return;
            }
            if (cU == 65535) {
                n0Var.s(this);
                n0Var.y(o0.Data);
            } else if (cU == '>') {
                n0Var.r();
                n0Var.y(o0.Data);
            } else {
                if (cU == '?' && (n0Var.f117102j instanceof j0.k)) {
                    return;
                }
                lVar.W0();
                n0Var.v(this);
                n0Var.y(o0.BeforeAttributeName);
            }
        }
    };
    public static final o0 SelfClosingStartTag = new o0("SelfClosingStartTag", 41) { // from class: org.jsoup.parser.o0.j0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == '>') {
                n0Var.f117102j.f117006g = true;
                n0Var.r();
                n0Var.y(o0.Data);
            } else if (cU == 65535) {
                n0Var.s(this);
                n0Var.y(o0.Data);
            } else {
                lVar.W0();
                n0Var.v(this);
                n0Var.y(o0.BeforeAttributeName);
            }
        }
    };
    public static final o0 BogusComment = new o0("BogusComment", 42) { // from class: org.jsoup.parser.o0.k0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            n0Var.f117105m.u(lVar.N('>'));
            char cW = lVar.W();
            if (cW == '>' || cW == 65535) {
                lVar.u();
                n0Var.p();
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 MarkupDeclarationOpen = new o0("MarkupDeclarationOpen", 43) { // from class: org.jsoup.parser.o0.l0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (lVar.k0("--")) {
                n0Var.g();
                n0Var.y(o0.CommentStart);
                return;
            }
            if (lVar.l0("DOCTYPE")) {
                n0Var.y(o0.Doctype);
                return;
            }
            if (lVar.k0("[CDATA[")) {
                n0Var.j();
                n0Var.y(o0.CdataSection);
            } else if (n0Var.f117099g == f.a.EnumC1285a.xml && lVar.q0()) {
                n0Var.k(true);
                n0Var.y(o0.TagName);
            } else {
                n0Var.v(this);
                n0Var.f();
                n0Var.y(o0.BogusComment);
            }
        }
    };
    public static final o0 MarkupProcessingOpen = new o0("MarkupProcessingOpen", 44) { // from class: org.jsoup.parser.o0.m0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (lVar.q0()) {
                n0Var.k(false);
                n0Var.y(o0.TagName);
            } else {
                n0Var.v(this);
                n0Var.f();
                n0Var.f117105m.t('?');
                n0Var.y(o0.BogusComment);
            }
        }
    };
    public static final o0 CommentStart = new o0("CommentStart", 45) { // from class: org.jsoup.parser.o0.n0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.f117105m.t(o0.replacementChar);
                n0Var.y(o0.Comment);
                return;
            }
            if (cU == '-') {
                n0Var.y(o0.CommentStartDash);
                return;
            }
            if (cU == '>') {
                n0Var.v(this);
                n0Var.p();
                n0Var.y(o0.Data);
            } else if (cU != 65535) {
                lVar.W0();
                n0Var.y(o0.Comment);
            } else {
                n0Var.s(this);
                n0Var.p();
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 CommentStartDash = new o0("CommentStartDash", 46) { // from class: org.jsoup.parser.o0.o0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.f117105m.t(o0.replacementChar);
                n0Var.y(o0.Comment);
                return;
            }
            if (cU == '-') {
                n0Var.y(o0.CommentEnd);
                return;
            }
            if (cU == '>') {
                n0Var.v(this);
                n0Var.p();
                n0Var.y(o0.Data);
            } else if (cU != 65535) {
                n0Var.f117105m.t(cU);
                n0Var.y(o0.Comment);
            } else {
                n0Var.s(this);
                n0Var.p();
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 Comment = new o0("Comment", 47) { // from class: org.jsoup.parser.o0.p0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cW = lVar.W();
            if (cW == 0) {
                n0Var.v(this);
                lVar.k();
                n0Var.f117105m.t(o0.replacementChar);
            } else if (cW == '-') {
                n0Var.a(o0.CommentEndDash);
            } else {
                if (cW != 65535) {
                    n0Var.f117105m.u(lVar.Q(org.objectweb.asm.signature.b.f117578c, 0));
                    return;
                }
                n0Var.s(this);
                n0Var.p();
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 CommentEndDash = new o0("CommentEndDash", 48) { // from class: org.jsoup.parser.o0.q0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                j0.d dVar = n0Var.f117105m;
                dVar.t(org.objectweb.asm.signature.b.f117578c);
                dVar.t(o0.replacementChar);
                n0Var.y(o0.Comment);
                return;
            }
            if (cU == '-') {
                n0Var.y(o0.CommentEnd);
                return;
            }
            if (cU == 65535) {
                n0Var.s(this);
                n0Var.p();
                n0Var.y(o0.Data);
            } else {
                j0.d dVar2 = n0Var.f117105m;
                dVar2.t(org.objectweb.asm.signature.b.f117578c);
                dVar2.t(cU);
                n0Var.y(o0.Comment);
            }
        }
    };
    public static final o0 CommentEnd = new o0("CommentEnd", 49) { // from class: org.jsoup.parser.o0.s0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                j0.d dVar = n0Var.f117105m;
                dVar.u("--");
                dVar.t(o0.replacementChar);
                n0Var.y(o0.Comment);
                return;
            }
            if (cU == '!') {
                n0Var.y(o0.CommentEndBang);
                return;
            }
            if (cU == '-') {
                n0Var.f117105m.t(org.objectweb.asm.signature.b.f117578c);
                return;
            }
            if (cU == '>') {
                n0Var.p();
                n0Var.y(o0.Data);
            } else if (cU == 65535) {
                n0Var.s(this);
                n0Var.p();
                n0Var.y(o0.Data);
            } else {
                j0.d dVar2 = n0Var.f117105m;
                dVar2.u("--");
                dVar2.t(cU);
                n0Var.y(o0.Comment);
            }
        }
    };
    public static final o0 CommentEndBang = new o0("CommentEndBang", 50) { // from class: org.jsoup.parser.o0.t0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                j0.d dVar = n0Var.f117105m;
                dVar.u("--!");
                dVar.t(o0.replacementChar);
                n0Var.y(o0.Comment);
                return;
            }
            if (cU == '-') {
                n0Var.f117105m.u("--!");
                n0Var.y(o0.CommentEndDash);
                return;
            }
            if (cU == '>') {
                n0Var.p();
                n0Var.y(o0.Data);
            } else if (cU == 65535) {
                n0Var.s(this);
                n0Var.p();
                n0Var.y(o0.Data);
            } else {
                j0.d dVar2 = n0Var.f117105m;
                dVar2.u("--!");
                dVar2.t(cU);
                n0Var.y(o0.Comment);
            }
        }
    };
    public static final o0 Doctype = new o0("Doctype", 51) { // from class: org.jsoup.parser.o0.u0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r' || cU == ' ') {
                n0Var.y(o0.BeforeDoctypeName);
                return;
            }
            if (cU != '>') {
                if (cU != 65535) {
                    n0Var.v(this);
                    n0Var.y(o0.BeforeDoctypeName);
                    return;
                }
                n0Var.s(this);
            }
            n0Var.v(this);
            n0Var.h();
            n0Var.f117104l.f117001i = true;
            n0Var.q();
            n0Var.y(o0.Data);
        }
    };
    public static final o0 BeforeDoctypeName = new o0("BeforeDoctypeName", 52) { // from class: org.jsoup.parser.o0.v0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (lVar.q0()) {
                n0Var.h();
                n0Var.y(o0.DoctypeName);
                return;
            }
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.h();
                n0Var.f117104l.f116997e.a(o0.replacementChar);
                n0Var.y(o0.DoctypeName);
                return;
            }
            if (cU != ' ') {
                if (cU == 65535) {
                    n0Var.s(this);
                    n0Var.h();
                    n0Var.f117104l.f117001i = true;
                    n0Var.q();
                    n0Var.y(o0.Data);
                    return;
                }
                if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r') {
                    return;
                }
                n0Var.h();
                n0Var.f117104l.f116997e.a(cU);
                n0Var.y(o0.DoctypeName);
            }
        }
    };
    public static final o0 DoctypeName = new o0("DoctypeName", 53) { // from class: org.jsoup.parser.o0.w0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (lVar.q0()) {
                n0Var.f117104l.f116997e.b(lVar.A());
                return;
            }
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.f117104l.f116997e.a(o0.replacementChar);
                return;
            }
            if (cU != ' ') {
                if (cU == '>') {
                    n0Var.q();
                    n0Var.y(o0.Data);
                    return;
                }
                if (cU == 65535) {
                    n0Var.s(this);
                    n0Var.f117104l.f117001i = true;
                    n0Var.q();
                    n0Var.y(o0.Data);
                    return;
                }
                if (cU != '\t' && cU != '\n' && cU != '\f' && cU != '\r') {
                    n0Var.f117104l.f116997e.a(cU);
                    return;
                }
            }
            n0Var.y(o0.AfterDoctypeName);
        }
    };
    public static final o0 AfterDoctypeName = new o0("AfterDoctypeName", 54) { // from class: org.jsoup.parser.o0.x0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            if (lVar.a0()) {
                n0Var.s(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
                return;
            }
            if (lVar.o0('\t', '\n', '\r', '\f', ' ')) {
                lVar.k();
                return;
            }
            if (lVar.m0('>')) {
                n0Var.q();
                n0Var.a(o0.Data);
                return;
            }
            if (lVar.l0("PUBLIC")) {
                n0Var.f117104l.f116998f = "PUBLIC";
                n0Var.y(o0.AfterDoctypePublicKeyword);
            } else if (lVar.l0("SYSTEM")) {
                n0Var.f117104l.f116998f = "SYSTEM";
                n0Var.y(o0.AfterDoctypeSystemKeyword);
            } else {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.a(o0.BogusDoctype);
            }
        }
    };
    public static final o0 AfterDoctypePublicKeyword = new o0("AfterDoctypePublicKeyword", 55) { // from class: org.jsoup.parser.o0.y0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r' || cU == ' ') {
                n0Var.y(o0.BeforeDoctypePublicIdentifier);
                return;
            }
            if (cU == '\"') {
                n0Var.v(this);
                n0Var.y(o0.DoctypePublicIdentifier_doubleQuoted);
                return;
            }
            if (cU == '\'') {
                n0Var.v(this);
                n0Var.y(o0.DoctypePublicIdentifier_singleQuoted);
                return;
            }
            if (cU == '>') {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
                return;
            }
            if (cU != 65535) {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.y(o0.BogusDoctype);
            } else {
                n0Var.s(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 BeforeDoctypePublicIdentifier = new o0("BeforeDoctypePublicIdentifier", 56) { // from class: org.jsoup.parser.o0.z0
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r' || cU == ' ') {
                return;
            }
            if (cU == '\"') {
                n0Var.y(o0.DoctypePublicIdentifier_doubleQuoted);
                return;
            }
            if (cU == '\'') {
                n0Var.y(o0.DoctypePublicIdentifier_singleQuoted);
                return;
            }
            if (cU == '>') {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
                return;
            }
            if (cU != 65535) {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.y(o0.BogusDoctype);
            } else {
                n0Var.s(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 DoctypePublicIdentifier_doubleQuoted = new o0("DoctypePublicIdentifier_doubleQuoted", 57) { // from class: org.jsoup.parser.o0.a1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.f117104l.f116999g.a(o0.replacementChar);
                return;
            }
            if (cU == '\"') {
                n0Var.y(o0.AfterDoctypePublicIdentifier);
                return;
            }
            if (cU == '>') {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
                return;
            }
            if (cU != 65535) {
                n0Var.f117104l.f116999g.a(cU);
                return;
            }
            n0Var.s(this);
            n0Var.f117104l.f117001i = true;
            n0Var.q();
            n0Var.y(o0.Data);
        }
    };
    public static final o0 DoctypePublicIdentifier_singleQuoted = new o0("DoctypePublicIdentifier_singleQuoted", 58) { // from class: org.jsoup.parser.o0.b1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.f117104l.f116999g.a(o0.replacementChar);
                return;
            }
            if (cU == '\'') {
                n0Var.y(o0.AfterDoctypePublicIdentifier);
                return;
            }
            if (cU == '>') {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
                return;
            }
            if (cU != 65535) {
                n0Var.f117104l.f116999g.a(cU);
                return;
            }
            n0Var.s(this);
            n0Var.f117104l.f117001i = true;
            n0Var.q();
            n0Var.y(o0.Data);
        }
    };
    public static final o0 AfterDoctypePublicIdentifier = new o0("AfterDoctypePublicIdentifier", 59) { // from class: org.jsoup.parser.o0.d1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r' || cU == ' ') {
                n0Var.y(o0.BetweenDoctypePublicAndSystemIdentifiers);
                return;
            }
            if (cU == '\"') {
                n0Var.v(this);
                n0Var.y(o0.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cU == '\'') {
                n0Var.v(this);
                n0Var.y(o0.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cU == '>') {
                n0Var.q();
                n0Var.y(o0.Data);
            } else if (cU != 65535) {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.y(o0.BogusDoctype);
            } else {
                n0Var.s(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 BetweenDoctypePublicAndSystemIdentifiers = new o0("BetweenDoctypePublicAndSystemIdentifiers", 60) { // from class: org.jsoup.parser.o0.e1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r' || cU == ' ') {
                return;
            }
            if (cU == '\"') {
                n0Var.v(this);
                n0Var.y(o0.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cU == '\'') {
                n0Var.v(this);
                n0Var.y(o0.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cU == '>') {
                n0Var.q();
                n0Var.y(o0.Data);
            } else if (cU != 65535) {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.y(o0.BogusDoctype);
            } else {
                n0Var.s(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 AfterDoctypeSystemKeyword = new o0("AfterDoctypeSystemKeyword", 61) { // from class: org.jsoup.parser.o0.f1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r' || cU == ' ') {
                n0Var.y(o0.BeforeDoctypeSystemIdentifier);
                return;
            }
            if (cU == '\"') {
                n0Var.v(this);
                n0Var.y(o0.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cU == '\'') {
                n0Var.v(this);
                n0Var.y(o0.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cU == '>') {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
                return;
            }
            if (cU != 65535) {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
            } else {
                n0Var.s(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 BeforeDoctypeSystemIdentifier = new o0("BeforeDoctypeSystemIdentifier", 62) { // from class: org.jsoup.parser.o0.g1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r' || cU == ' ') {
                return;
            }
            if (cU == '\"') {
                n0Var.y(o0.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cU == '\'') {
                n0Var.y(o0.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cU == '>') {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
                return;
            }
            if (cU != 65535) {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.y(o0.BogusDoctype);
            } else {
                n0Var.s(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 DoctypeSystemIdentifier_doubleQuoted = new o0("DoctypeSystemIdentifier_doubleQuoted", 63) { // from class: org.jsoup.parser.o0.h1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.f117104l.f117000h.a(o0.replacementChar);
                return;
            }
            if (cU == '\"') {
                n0Var.y(o0.AfterDoctypeSystemIdentifier);
                return;
            }
            if (cU == '>') {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
                return;
            }
            if (cU != 65535) {
                n0Var.f117104l.f117000h.a(cU);
                return;
            }
            n0Var.s(this);
            n0Var.f117104l.f117001i = true;
            n0Var.q();
            n0Var.y(o0.Data);
        }
    };
    public static final o0 DoctypeSystemIdentifier_singleQuoted = new o0("DoctypeSystemIdentifier_singleQuoted", 64) { // from class: org.jsoup.parser.o0.i1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == 0) {
                n0Var.v(this);
                n0Var.f117104l.f117000h.a(o0.replacementChar);
                return;
            }
            if (cU == '\'') {
                n0Var.y(o0.AfterDoctypeSystemIdentifier);
                return;
            }
            if (cU == '>') {
                n0Var.v(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
                return;
            }
            if (cU != 65535) {
                n0Var.f117104l.f117000h.a(cU);
                return;
            }
            n0Var.s(this);
            n0Var.f117104l.f117001i = true;
            n0Var.q();
            n0Var.y(o0.Data);
        }
    };
    public static final o0 AfterDoctypeSystemIdentifier = new o0("AfterDoctypeSystemIdentifier", 65) { // from class: org.jsoup.parser.o0.j1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r' || cU == ' ') {
                return;
            }
            if (cU == '>') {
                n0Var.q();
                n0Var.y(o0.Data);
            } else if (cU != 65535) {
                n0Var.v(this);
                n0Var.y(o0.BogusDoctype);
            } else {
                n0Var.s(this);
                n0Var.f117104l.f117001i = true;
                n0Var.q();
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 BogusDoctype = new o0("BogusDoctype", 66) { // from class: org.jsoup.parser.o0.k1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cU = lVar.u();
            if (cU == '>') {
                n0Var.q();
                n0Var.y(o0.Data);
            } else {
                if (cU != 65535) {
                    return;
                }
                n0Var.q();
                n0Var.y(o0.Data);
            }
        }
    };
    public static final o0 CdataSection = new o0("CdataSection", 67) { // from class: org.jsoup.parser.o0.l1
        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            n0Var.f117098f.b(lVar.P("]]>"));
            if (lVar.k0("]]>") || lVar.a0()) {
                n0Var.n(new j0.b(n0Var.f117098f.h()));
                n0Var.y(o0.Data);
            }
        }
    };
    private static final /* synthetic */ o0[] $VALUES = a();
    static final char[] attributeNameCharsSorted = {'\t', '\n', '\f', '\r', ' ', '\"', '\'', '/', '<', org.objectweb.asm.signature.b.f117579d, '>', '?'};
    static final char[] attributeValueUnquoted = {0, '\t', '\n', '\f', '\r', ' ', '\"', '&', '\'', '<', org.objectweb.asm.signature.b.f117579d, '>', '`'};
    private static final char replacementChar = 65533;
    private static final String replacementStr = String.valueOf(replacementChar);

    /* JADX INFO: compiled from: TokeniserState.java */
    enum k extends o0 {
        k(String str, int i10) {
            super(str, i10);
        }

        @Override // org.jsoup.parser.o0
        void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar) {
            char cW = lVar.W();
            if (cW == 0) {
                n0Var.v(this);
                n0Var.l(lVar.u());
            } else {
                if (cW == '&') {
                    n0Var.a(o0.CharacterReferenceInData);
                    return;
                }
                if (cW == '<') {
                    n0Var.a(o0.TagOpen);
                } else if (cW != 65535) {
                    n0Var.m(lVar.x());
                } else {
                    n0Var.n(new j0.f());
                }
            }
        }
    }

    private o0(String str, int i10) {
    }

    private static /* synthetic */ o0[] a() {
        return new o0[]{Data, CharacterReferenceInData, Rcdata, CharacterReferenceInRcdata, Rawtext, ScriptData, PLAINTEXT, TagOpen, EndTagOpen, TagName, RcdataLessthanSign, RCDATAEndTagOpen, RCDATAEndTagName, RawtextLessthanSign, RawtextEndTagOpen, RawtextEndTagName, ScriptDataLessthanSign, ScriptDataEndTagOpen, ScriptDataEndTagName, ScriptDataEscapeStart, ScriptDataEscapeStartDash, ScriptDataEscaped, ScriptDataEscapedDash, ScriptDataEscapedDashDash, ScriptDataEscapedLessthanSign, ScriptDataEscapedEndTagOpen, ScriptDataEscapedEndTagName, ScriptDataDoubleEscapeStart, ScriptDataDoubleEscaped, ScriptDataDoubleEscapedDash, ScriptDataDoubleEscapedDashDash, ScriptDataDoubleEscapedLessthanSign, ScriptDataDoubleEscapeEnd, BeforeAttributeName, AttributeName, AfterAttributeName, BeforeAttributeValue, AttributeValue_doubleQuoted, AttributeValue_singleQuoted, AttributeValue_unquoted, AfterAttributeValue_quoted, SelfClosingStartTag, BogusComment, MarkupDeclarationOpen, MarkupProcessingOpen, CommentStart, CommentStartDash, Comment, CommentEndDash, CommentEnd, CommentEndBang, Doctype, BeforeDoctypeName, DoctypeName, AfterDoctypeName, AfterDoctypePublicKeyword, BeforeDoctypePublicIdentifier, DoctypePublicIdentifier_doubleQuoted, DoctypePublicIdentifier_singleQuoted, AfterDoctypePublicIdentifier, BetweenDoctypePublicAndSystemIdentifiers, AfterDoctypeSystemKeyword, BeforeDoctypeSystemIdentifier, DoctypeSystemIdentifier_doubleQuoted, DoctypeSystemIdentifier_singleQuoted, AfterDoctypeSystemIdentifier, BogusDoctype, CdataSection};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar, o0 o0Var, o0 o0Var2) {
        if (lVar.q0()) {
            String strA = lVar.A();
            n0Var.f117098f.b(strA);
            n0Var.m(strA);
            return;
        }
        char cU = lVar.u();
        if (cU != '\t' && cU != '\n' && cU != '\f' && cU != '\r' && cU != ' ' && cU != '/' && cU != '>') {
            lVar.W0();
            n0Var.y(o0Var2);
        } else {
            if (n0Var.f117098f.h().equals("script")) {
                n0Var.y(o0Var);
            } else {
                n0Var.y(o0Var2);
            }
            n0Var.l(cU);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar, o0 o0Var) {
        if (lVar.q0()) {
            String strL = lVar.L();
            n0Var.f117102j.z(strL);
            n0Var.f117098f.b(strL);
            return;
        }
        if (n0Var.w() && !lVar.a0()) {
            char cU = lVar.u();
            if (cU == '\t' || cU == '\n' || cU == '\f' || cU == '\r' || cU == ' ') {
                n0Var.y(BeforeAttributeName);
                return;
            }
            if (cU == '/') {
                n0Var.y(SelfClosingStartTag);
                return;
            } else {
                if (cU == '>') {
                    n0Var.r();
                    n0Var.y(Data);
                    return;
                }
                n0Var.f117098f.a(cU);
            }
        }
        n0Var.m("</");
        n0Var.m(n0Var.f117098f.h());
        n0Var.y(o0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(org.jsoup.parser.n0 n0Var, o0 o0Var) {
        int[] iArrE = n0Var.e(null, false);
        if (iArrE == null) {
            n0Var.l('&');
        } else {
            n0Var.o(iArrE);
        }
        n0Var.y(o0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar, o0 o0Var, o0 o0Var2) {
        if (lVar.q0()) {
            n0Var.i(false);
            n0Var.y(o0Var);
        } else {
            n0Var.m("</");
            n0Var.y(o0Var2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar, o0 o0Var, o0 o0Var2) {
        char cW = lVar.W();
        if (cW == 0) {
            n0Var.v(o0Var);
            lVar.k();
            n0Var.l(replacementChar);
        } else if (cW == '<') {
            n0Var.a(o0Var2);
        } else if (cW != 65535) {
            n0Var.m(lVar.K());
        } else {
            n0Var.n(new j0.f());
        }
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) $VALUES.clone();
    }

    abstract void j(org.jsoup.parser.n0 n0Var, org.jsoup.parser.l lVar);

    o0(String str, int i10, k kVar) {
    }
}