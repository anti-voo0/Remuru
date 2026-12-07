.class public Lorg/jsoup/nodes/f;
.super Lorg/jsoup/nodes/o;
.source "Document.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/jsoup/nodes/f$a;,
        Lorg/jsoup/nodes/f$b;
    }
.end annotation


# static fields
.field private static final t:Lorg/jsoup/select/k;


# instance fields
.field private o:Lorg/jsoup/a;

.field private p:Lorg/jsoup/nodes/f$a;

.field private q:Lorg/jsoup/parser/r;

.field private r:Lorg/jsoup/nodes/f$b;

.field private final s:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lorg/jsoup/select/k$n0;

    .line 3
    const-string v1, "title"

    .line 5
    invoke-direct {v0, v1}, Lorg/jsoup/select/k$n0;-><init>(Ljava/lang/String;)V

    .line 8
    sput-object v0, Lorg/jsoup/nodes/f;->t:Lorg/jsoup/select/k;

    .line 10
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 8
    const-string v0, "http://www.w3.org/1999/xhtml"

    invoke-direct {p0, v0, p1}, Lorg/jsoup/nodes/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lorg/jsoup/parser/r;->e()Lorg/jsoup/parser/r;

    move-result-object v0

    invoke-direct {p0, p1, p2, v0}, Lorg/jsoup/nodes/f;-><init>(Ljava/lang/String;Ljava/lang/String;Lorg/jsoup/parser/r;)V

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;Ljava/lang/String;Lorg/jsoup/parser/r;)V
    .locals 2

    .prologue
    .line 2
    new-instance v0, Lorg/jsoup/parser/t;

    const-string v1, "#root"

    invoke-direct {v0, v1, p1}, Lorg/jsoup/parser/t;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x0

    .line 3
    invoke-direct {p0, v0, p2, p1}, Lorg/jsoup/nodes/o;-><init>(Lorg/jsoup/parser/t;Ljava/lang/String;Lorg/jsoup/nodes/b;)V

    .line 4
    new-instance p1, Lorg/jsoup/nodes/f$a;

    invoke-direct {p1}, Lorg/jsoup/nodes/f$a;-><init>()V

    iput-object p1, p0, Lorg/jsoup/nodes/f;->p:Lorg/jsoup/nodes/f$a;

    .line 5
    sget-object p1, Lorg/jsoup/nodes/f$b;->noQuirks:Lorg/jsoup/nodes/f$b;

    iput-object p1, p0, Lorg/jsoup/nodes/f;->r:Lorg/jsoup/nodes/f$b;

    .line 6
    iput-object p2, p0, Lorg/jsoup/nodes/f;->s:Ljava/lang/String;

    .line 7
    iput-object p3, p0, Lorg/jsoup/nodes/f;->q:Lorg/jsoup/parser/r;

    return-void
.end method

.method private C4()Lorg/jsoup/nodes/o;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/o;->i2()Lorg/jsoup/nodes/o;

    .line 4
    move-result-object v0

    .line 5
    :goto_0
    const-string v1, "html"

    .line 7
    if-eqz v0, :cond_1

    .line 9
    invoke-virtual {v0, v1}, Lorg/jsoup/nodes/v;->o0(Ljava/lang/String;)Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    return-object v0

    .line 16
    :cond_0
    invoke-virtual {v0}, Lorg/jsoup/nodes/v;->p0()Lorg/jsoup/nodes/o;

    .line 19
    move-result-object v0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p0, v1}, Lorg/jsoup/nodes/o;->q1(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public static v4(Ljava/lang/String;)Lorg/jsoup/nodes/f;
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Lorg/jsoup/helper/k;->q(Ljava/lang/Object;)V

    .line 4
    new-instance v0, Lorg/jsoup/nodes/f;

    .line 6
    invoke-direct {v0, p0}, Lorg/jsoup/nodes/f;-><init>(Ljava/lang/String;)V

    .line 9
    const-string p0, "html"

    .line 11
    invoke-virtual {v0, p0}, Lorg/jsoup/nodes/o;->q1(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 14
    move-result-object p0

    .line 15
    const-string v1, "head"

    .line 17
    invoke-virtual {p0, v1}, Lorg/jsoup/nodes/o;->q1(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 20
    const-string v1, "body"

    .line 22
    invoke-virtual {p0, v1}, Lorg/jsoup/nodes/o;->q1(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 25
    return-object v0
.end method

.method private x4()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/f;->E4()Lorg/jsoup/nodes/f$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lorg/jsoup/nodes/f$a;->o()Lorg/jsoup/nodes/f$a$a;

    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lorg/jsoup/nodes/f$a$a;->html:Lorg/jsoup/nodes/f$a$a;

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    const-string v0, "meta[charset]"

    .line 15
    invoke-virtual {p0, v0}, Lorg/jsoup/nodes/o;->B3(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 18
    move-result-object v0

    .line 19
    const-string v1, "charset"

    .line 21
    if-eqz v0, :cond_0

    .line 23
    invoke-virtual {p0}, Lorg/jsoup/nodes/f;->n4()Ljava/nio/charset/Charset;

    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Ljava/nio/charset/Charset;->displayName()Ljava/lang/String;

    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v0, v1, v2}, Lorg/jsoup/nodes/o;->v1(Ljava/lang/String;Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {p0}, Lorg/jsoup/nodes/f;->B4()Lorg/jsoup/nodes/o;

    .line 38
    move-result-object v0

    .line 39
    const-string v2, "meta"

    .line 41
    invoke-virtual {v0, v2}, Lorg/jsoup/nodes/o;->q1(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0}, Lorg/jsoup/nodes/f;->n4()Ljava/nio/charset/Charset;

    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2}, Ljava/nio/charset/Charset;->displayName()Ljava/lang/String;

    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v0, v1, v2}, Lorg/jsoup/nodes/o;->v1(Ljava/lang/String;Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 56
    :goto_0
    const-string v0, "meta[name=charset]"

    .line 58
    invoke-virtual {p0, v0}, Lorg/jsoup/nodes/o;->z3(Ljava/lang/String;)Lorg/jsoup/select/h;

    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, Lorg/jsoup/select/h;->G0()Lorg/jsoup/select/h;

    .line 65
    return-void

    .line 66
    :cond_1
    sget-object v1, Lorg/jsoup/nodes/f$a$a;->xml:Lorg/jsoup/nodes/f$a$a;

    .line 68
    if-ne v0, v1, :cond_2

    .line 70
    invoke-direct {p0}, Lorg/jsoup/nodes/f;->y4()Lorg/jsoup/nodes/c0;

    .line 73
    move-result-object v0

    .line 74
    const-string v1, "version"

    .line 76
    const-string v2, "1.0"

    .line 78
    invoke-virtual {v0, v1, v2}, Lorg/jsoup/nodes/u;->m(Ljava/lang/String;Ljava/lang/String;)Lorg/jsoup/nodes/v;

    .line 81
    invoke-virtual {p0}, Lorg/jsoup/nodes/f;->n4()Ljava/nio/charset/Charset;

    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v1}, Ljava/nio/charset/Charset;->displayName()Ljava/lang/String;

    .line 88
    move-result-object v1

    .line 89
    const-string v2, "encoding"

    .line 91
    invoke-virtual {v0, v2, v1}, Lorg/jsoup/nodes/u;->m(Ljava/lang/String;Ljava/lang/String;)Lorg/jsoup/nodes/v;

    .line 94
    :cond_2
    return-void
.end method

.method private y4()Lorg/jsoup/nodes/c0;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/v;->X()Lorg/jsoup/nodes/v;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lorg/jsoup/nodes/c0;

    .line 7
    const-string v2, "xml"

    .line 9
    if-eqz v1, :cond_0

    .line 11
    check-cast v0, Lorg/jsoup/nodes/c0;

    .line 13
    invoke-virtual {v0}, Lorg/jsoup/nodes/c0;->o1()Ljava/lang/String;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 23
    return-object v0

    .line 24
    :cond_0
    new-instance v0, Lorg/jsoup/nodes/c0;

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-direct {v0, v2, v1}, Lorg/jsoup/nodes/c0;-><init>(Ljava/lang/String;Z)V

    .line 30
    invoke-virtual {p0, v0}, Lorg/jsoup/nodes/o;->k3(Lorg/jsoup/nodes/v;)Lorg/jsoup/nodes/o;

    .line 33
    return-object v0
.end method


# virtual methods
.method public A4()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lorg/jsoup/nodes/t;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "form"

    .line 3
    invoke-virtual {p0, v0}, Lorg/jsoup/nodes/o;->z3(Ljava/lang/String;)Lorg/jsoup/select/h;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lorg/jsoup/select/h;->i0()Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public B4()Lorg/jsoup/nodes/o;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lorg/jsoup/nodes/f;->C4()Lorg/jsoup/nodes/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lorg/jsoup/nodes/o;->i2()Lorg/jsoup/nodes/o;

    .line 8
    move-result-object v1

    .line 9
    :goto_0
    const-string v2, "head"

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-virtual {v1, v2}, Lorg/jsoup/nodes/v;->o0(Ljava/lang/String;)Z

    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 19
    return-object v1

    .line 20
    :cond_0
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->p0()Lorg/jsoup/nodes/o;

    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {v0, v2}, Lorg/jsoup/nodes/o;->m3(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public D4()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/nodes/f;->s:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public E4()Lorg/jsoup/nodes/f$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/nodes/f;->p:Lorg/jsoup/nodes/f$a;

    .line 3
    return-object v0
.end method

.method public G4(Lorg/jsoup/nodes/f$a;)Lorg/jsoup/nodes/f;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lorg/jsoup/helper/k;->q(Ljava/lang/Object;)V

    .line 4
    iput-object p1, p0, Lorg/jsoup/nodes/f;->p:Lorg/jsoup/nodes/f$a;

    .line 6
    return-object p0
.end method

.method public H4(Lorg/jsoup/parser/r;)Lorg/jsoup/nodes/f;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lorg/jsoup/nodes/f;->q:Lorg/jsoup/parser/r;

    .line 3
    return-object p0
.end method

.method public J4()Lorg/jsoup/parser/r;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/nodes/f;->q:Lorg/jsoup/parser/r;

    .line 3
    return-object v0
.end method

.method public K4()Lorg/jsoup/nodes/f$b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/nodes/f;->r:Lorg/jsoup/nodes/f$b;

    .line 3
    return-object v0
.end method

.method public L4(Lorg/jsoup/nodes/f$b;)Lorg/jsoup/nodes/f;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lorg/jsoup/nodes/f;->r:Lorg/jsoup/nodes/f$b;

    .line 3
    return-object p0
.end method

.method public bridge synthetic M()Lorg/jsoup/nodes/v;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/f;->q4()Lorg/jsoup/nodes/f;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public M4()Lorg/jsoup/nodes/f;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lorg/jsoup/nodes/f;

    .line 3
    invoke-virtual {p0}, Lorg/jsoup/nodes/o;->W3()Lorg/jsoup/parser/t;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lorg/jsoup/parser/t;->p()Ljava/lang/String;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lorg/jsoup/nodes/o;->q()Ljava/lang/String;

    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, Lorg/jsoup/nodes/f;->q:Lorg/jsoup/parser/r;

    .line 17
    invoke-direct {v0, v1, v2, v3}, Lorg/jsoup/nodes/f;-><init>(Ljava/lang/String;Ljava/lang/String;Lorg/jsoup/parser/r;)V

    .line 20
    iget-object v1, p0, Lorg/jsoup/nodes/o;->h:Lorg/jsoup/nodes/b;

    .line 22
    if-eqz v1, :cond_0

    .line 24
    invoke-virtual {v1}, Lorg/jsoup/nodes/b;->q()Lorg/jsoup/nodes/b;

    .line 27
    move-result-object v1

    .line 28
    iput-object v1, v0, Lorg/jsoup/nodes/o;->h:Lorg/jsoup/nodes/b;

    .line 30
    :cond_0
    iget-object v1, p0, Lorg/jsoup/nodes/f;->p:Lorg/jsoup/nodes/f$a;

    .line 32
    invoke-virtual {v1}, Lorg/jsoup/nodes/f$a;->d()Lorg/jsoup/nodes/f$a;

    .line 35
    move-result-object v1

    .line 36
    iput-object v1, v0, Lorg/jsoup/nodes/f;->p:Lorg/jsoup/nodes/f$a;

    .line 38
    return-object v0
.end method

.method public bridge synthetic N1()Lorg/jsoup/nodes/o;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/f;->q4()Lorg/jsoup/nodes/f;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public N4()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/f;->B4()Lorg/jsoup/nodes/o;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lorg/jsoup/nodes/f;->t:Lorg/jsoup/select/k;

    .line 7
    invoke-virtual {v0, v1}, Lorg/jsoup/nodes/o;->C3(Lorg/jsoup/select/k;)Lorg/jsoup/nodes/o;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0}, Lorg/jsoup/nodes/o;->a4()Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lorg/jsoup/internal/w;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    return-object v0

    .line 26
    :cond_0
    const-string v0, ""

    .line 28
    return-object v0
.end method

.method public O4(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Lorg/jsoup/helper/k;->q(Ljava/lang/Object;)V

    .line 4
    invoke-virtual {p0}, Lorg/jsoup/nodes/f;->B4()Lorg/jsoup/nodes/o;

    .line 7
    move-result-object v0

    .line 8
    sget-object v1, Lorg/jsoup/nodes/f;->t:Lorg/jsoup/select/k;

    .line 10
    invoke-virtual {v0, v1}, Lorg/jsoup/nodes/o;->C3(Lorg/jsoup/select/k;)Lorg/jsoup/nodes/o;

    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    invoke-virtual {p0}, Lorg/jsoup/nodes/f;->B4()Lorg/jsoup/nodes/o;

    .line 19
    move-result-object v0

    .line 20
    const-string v1, "title"

    .line 22
    invoke-virtual {v0, v1}, Lorg/jsoup/nodes/o;->q1(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 25
    move-result-object v0

    .line 26
    :cond_0
    invoke-virtual {v0, p1}, Lorg/jsoup/nodes/o;->b4(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 29
    return-void
.end method

.method public bridge synthetic S3()Lorg/jsoup/nodes/o;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/f;->M4()Lorg/jsoup/nodes/f;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic X0()Lorg/jsoup/nodes/v;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/f;->M4()Lorg/jsoup/nodes/f;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b4(Ljava/lang/String;)Lorg/jsoup/nodes/o;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/f;->m4()Lorg/jsoup/nodes/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lorg/jsoup/nodes/o;->b4(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 8
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/f;->q4()Lorg/jsoup/nodes/f;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public m4()Lorg/jsoup/nodes/o;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lorg/jsoup/nodes/f;->C4()Lorg/jsoup/nodes/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lorg/jsoup/nodes/o;->i2()Lorg/jsoup/nodes/o;

    .line 8
    move-result-object v1

    .line 9
    :goto_0
    const-string v2, "body"

    .line 11
    if-eqz v1, :cond_2

    .line 13
    invoke-virtual {v1, v2}, Lorg/jsoup/nodes/v;->o0(Ljava/lang/String;)Z

    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_1

    .line 19
    const-string v2, "frameset"

    .line 21
    invoke-virtual {v1, v2}, Lorg/jsoup/nodes/v;->o0(Ljava/lang/String;)Z

    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->p0()Lorg/jsoup/nodes/o;

    .line 31
    move-result-object v1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    :goto_1
    return-object v1

    .line 34
    :cond_2
    invoke-virtual {v0, v2}, Lorg/jsoup/nodes/o;->q1(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 37
    move-result-object v0

    .line 38
    return-object v0
.end method

.method public n4()Ljava/nio/charset/Charset;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/nodes/f;->p:Lorg/jsoup/nodes/f$a;

    .line 3
    invoke-virtual {v0}, Lorg/jsoup/nodes/f$a;->a()Ljava/nio/charset/Charset;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public p4(Ljava/nio/charset/Charset;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/nodes/f;->p:Lorg/jsoup/nodes/f$a;

    .line 3
    invoke-virtual {v0, p1}, Lorg/jsoup/nodes/f$a;->c(Ljava/nio/charset/Charset;)Lorg/jsoup/nodes/f$a;

    .line 6
    invoke-direct {p0}, Lorg/jsoup/nodes/f;->x4()V

    .line 9
    return-void
.end method

.method public q4()Lorg/jsoup/nodes/f;
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Lorg/jsoup/nodes/o;->N1()Lorg/jsoup/nodes/o;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lorg/jsoup/nodes/f;

    .line 7
    iget-object v1, p0, Lorg/jsoup/nodes/o;->h:Lorg/jsoup/nodes/b;

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-virtual {v1}, Lorg/jsoup/nodes/b;->q()Lorg/jsoup/nodes/b;

    .line 14
    move-result-object v1

    .line 15
    iput-object v1, v0, Lorg/jsoup/nodes/o;->h:Lorg/jsoup/nodes/b;

    .line 17
    :cond_0
    iget-object v1, p0, Lorg/jsoup/nodes/f;->p:Lorg/jsoup/nodes/f$a;

    .line 19
    invoke-virtual {v1}, Lorg/jsoup/nodes/f$a;->d()Lorg/jsoup/nodes/f$a;

    .line 22
    move-result-object v1

    .line 23
    iput-object v1, v0, Lorg/jsoup/nodes/f;->p:Lorg/jsoup/nodes/f$a;

    .line 25
    return-object v0
.end method

.method public r0()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "#document"

    .line 3
    return-object v0
.end method

.method public r4()Lorg/jsoup/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/nodes/f;->o:Lorg/jsoup/a;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lorg/jsoup/helper/d;

    .line 7
    invoke-direct {v0}, Lorg/jsoup/helper/d;-><init>()V

    .line 10
    :cond_0
    return-object v0
.end method

.method public s4(Lorg/jsoup/a;)Lorg/jsoup/nodes/f;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lorg/jsoup/helper/k;->q(Ljava/lang/Object;)V

    .line 4
    iput-object p1, p0, Lorg/jsoup/nodes/f;->o:Lorg/jsoup/a;

    .line 6
    return-object p0
.end method

.method public u4(Ljava/lang/String;)Lorg/jsoup/nodes/o;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lorg/jsoup/nodes/o;

    .line 3
    iget-object v1, p0, Lorg/jsoup/nodes/f;->q:Lorg/jsoup/parser/r;

    .line 5
    invoke-virtual {v1}, Lorg/jsoup/parser/r;->w()Lorg/jsoup/parser/i0;

    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lorg/jsoup/nodes/f;->q:Lorg/jsoup/parser/r;

    .line 11
    invoke-virtual {v2}, Lorg/jsoup/parser/r;->b()Ljava/lang/String;

    .line 14
    move-result-object v2

    .line 15
    sget-object v3, Lorg/jsoup/parser/q;->d:Lorg/jsoup/parser/q;

    .line 17
    invoke-virtual {v1, p1, v2, v3}, Lorg/jsoup/parser/i0;->x(Ljava/lang/String;Ljava/lang/String;Lorg/jsoup/parser/q;)Lorg/jsoup/parser/t;

    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0}, Lorg/jsoup/nodes/o;->q()Ljava/lang/String;

    .line 24
    move-result-object v1

    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-direct {v0, p1, v1, v2}, Lorg/jsoup/nodes/o;-><init>(Lorg/jsoup/parser/t;Ljava/lang/String;Lorg/jsoup/nodes/b;)V

    .line 29
    return-object v0
.end method

.method public w4()Lorg/jsoup/nodes/g;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/nodes/o;->g:Lorg/jsoup/nodes/o$a;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :cond_0
    if-ge v2, v1, :cond_2

    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 16
    check-cast v3, Lorg/jsoup/nodes/v;

    .line 18
    instance-of v4, v3, Lorg/jsoup/nodes/g;

    .line 20
    if-eqz v4, :cond_1

    .line 22
    check-cast v3, Lorg/jsoup/nodes/g;

    .line 24
    return-object v3

    .line 25
    :cond_1
    instance-of v3, v3, Lorg/jsoup/nodes/u;

    .line 27
    if-nez v3, :cond_0

    .line 29
    :cond_2
    const/4 v0, 0x0

    .line 30
    return-object v0
.end method

.method public x0()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lorg/jsoup/nodes/o;->N2()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public z4(Ljava/lang/String;)Lorg/jsoup/nodes/t;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lorg/jsoup/nodes/o;->z3(Ljava/lang/String;)Lorg/jsoup/select/h;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    :cond_0
    if-ge v2, v1, :cond_1

    .line 12
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v3

    .line 16
    add-int/lit8 v2, v2, 0x1

    .line 18
    check-cast v3, Lorg/jsoup/nodes/o;

    .line 20
    instance-of v4, v3, Lorg/jsoup/nodes/t;

    .line 22
    if-eqz v4, :cond_0

    .line 24
    check-cast v3, Lorg/jsoup/nodes/t;

    .line 26
    return-object v3

    .line 27
    :cond_1
    const-string v0, "No form elements matched the query \'%s\' in the document."

    .line 29
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 32
    move-result-object p1

    .line 33
    invoke-static {v0, p1}, Lorg/jsoup/helper/k;->g(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 36
    const/4 p1, 0x0

    .line 37
    throw p1
.end method
