.class public final Lcom/google/zxing/client/result/d;
.super Lcom/google/zxing/client/result/q;
.source "AddressBookParsedResult.java"


# instance fields
.field private final b:[Ljava/lang/String;

.field private final c:[Ljava/lang/String;

.field private final d:Ljava/lang/String;

.field private final e:[Ljava/lang/String;

.field private final f:[Ljava/lang/String;

.field private final g:[Ljava/lang/String;

.field private final h:[Ljava/lang/String;

.field private final i:Ljava/lang/String;

.field private final j:Ljava/lang/String;

.field private final k:[Ljava/lang/String;

.field private final l:[Ljava/lang/String;

.field private final m:Ljava/lang/String;

.field private final n:Ljava/lang/String;

.field private final o:Ljava/lang/String;

.field private final p:[Ljava/lang/String;

.field private final q:[Ljava/lang/String;


# direct methods
.method public constructor <init>([Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 2
    sget-object v0, Lcom/google/zxing/client/result/r;->ADDRESSBOOK:Lcom/google/zxing/client/result/r;

    invoke-direct {p0, v0}, Lcom/google/zxing/client/result/q;-><init>(Lcom/google/zxing/client/result/r;)V

    if-eqz p4, :cond_1

    if-eqz p5, :cond_1

    .line 3
    array-length v0, p4

    array-length v1, p5

    if-ne v0, v1, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Phone numbers and types lengths differ"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    if-eqz p6, :cond_3

    if-eqz p7, :cond_3

    .line 5
    array-length v0, p6

    array-length v1, p7

    if-ne v0, v1, :cond_2

    goto :goto_1

    .line 6
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Emails and types lengths differ"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    :goto_1
    if-eqz p10, :cond_5

    if-eqz p11, :cond_5

    .line 7
    array-length v0, p10

    array-length v1, p11

    if-ne v0, v1, :cond_4

    goto :goto_2

    .line 8
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Addresses and types lengths differ"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 9
    :cond_5
    :goto_2
    iput-object p1, p0, Lcom/google/zxing/client/result/d;->b:[Ljava/lang/String;

    .line 10
    iput-object p2, p0, Lcom/google/zxing/client/result/d;->c:[Ljava/lang/String;

    .line 11
    iput-object p3, p0, Lcom/google/zxing/client/result/d;->d:Ljava/lang/String;

    .line 12
    iput-object p4, p0, Lcom/google/zxing/client/result/d;->e:[Ljava/lang/String;

    .line 13
    iput-object p5, p0, Lcom/google/zxing/client/result/d;->f:[Ljava/lang/String;

    .line 14
    iput-object p6, p0, Lcom/google/zxing/client/result/d;->g:[Ljava/lang/String;

    .line 15
    iput-object p7, p0, Lcom/google/zxing/client/result/d;->h:[Ljava/lang/String;

    .line 16
    iput-object p8, p0, Lcom/google/zxing/client/result/d;->i:Ljava/lang/String;

    .line 17
    iput-object p9, p0, Lcom/google/zxing/client/result/d;->j:Ljava/lang/String;

    .line 18
    iput-object p10, p0, Lcom/google/zxing/client/result/d;->k:[Ljava/lang/String;

    .line 19
    iput-object p11, p0, Lcom/google/zxing/client/result/d;->l:[Ljava/lang/String;

    move-object p1, p12

    .line 20
    iput-object p1, p0, Lcom/google/zxing/client/result/d;->m:Ljava/lang/String;

    move-object p1, p13

    .line 21
    iput-object p1, p0, Lcom/google/zxing/client/result/d;->n:Ljava/lang/String;

    move-object/from16 p1, p14

    .line 22
    iput-object p1, p0, Lcom/google/zxing/client/result/d;->o:Ljava/lang/String;

    move-object/from16 p1, p15

    .line 23
    iput-object p1, p0, Lcom/google/zxing/client/result/d;->p:[Ljava/lang/String;

    move-object/from16 p1, p16

    .line 24
    iput-object p1, p0, Lcom/google/zxing/client/result/d;->q:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>([Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V
    .locals 17

    .prologue
    const/4 v15, 0x0

    const/16 v16, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move-object/from16 v10, p6

    move-object/from16 v11, p7

    .line 1
    invoke-direct/range {v0 .. v16}, Lcom/google/zxing/client/result/d;-><init>([Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const/16 v1, 0x64

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    iget-object v1, p0, Lcom/google/zxing/client/result/d;->b:[Ljava/lang/String;

    .line 10
    invoke-static {v1, v0}, Lcom/google/zxing/client/result/q;->d([Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 13
    iget-object v1, p0, Lcom/google/zxing/client/result/d;->c:[Ljava/lang/String;

    .line 15
    invoke-static {v1, v0}, Lcom/google/zxing/client/result/q;->d([Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 18
    iget-object v1, p0, Lcom/google/zxing/client/result/d;->d:Ljava/lang/String;

    .line 20
    invoke-static {v1, v0}, Lcom/google/zxing/client/result/q;->c(Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 23
    iget-object v1, p0, Lcom/google/zxing/client/result/d;->o:Ljava/lang/String;

    .line 25
    invoke-static {v1, v0}, Lcom/google/zxing/client/result/q;->c(Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 28
    iget-object v1, p0, Lcom/google/zxing/client/result/d;->m:Ljava/lang/String;

    .line 30
    invoke-static {v1, v0}, Lcom/google/zxing/client/result/q;->c(Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 33
    iget-object v1, p0, Lcom/google/zxing/client/result/d;->k:[Ljava/lang/String;

    .line 35
    invoke-static {v1, v0}, Lcom/google/zxing/client/result/q;->d([Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 38
    iget-object v1, p0, Lcom/google/zxing/client/result/d;->e:[Ljava/lang/String;

    .line 40
    invoke-static {v1, v0}, Lcom/google/zxing/client/result/q;->d([Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 43
    iget-object v1, p0, Lcom/google/zxing/client/result/d;->g:[Ljava/lang/String;

    .line 45
    invoke-static {v1, v0}, Lcom/google/zxing/client/result/q;->d([Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 48
    iget-object v1, p0, Lcom/google/zxing/client/result/d;->i:Ljava/lang/String;

    .line 50
    invoke-static {v1, v0}, Lcom/google/zxing/client/result/q;->c(Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 53
    iget-object v1, p0, Lcom/google/zxing/client/result/d;->p:[Ljava/lang/String;

    .line 55
    invoke-static {v1, v0}, Lcom/google/zxing/client/result/q;->d([Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 58
    iget-object v1, p0, Lcom/google/zxing/client/result/d;->n:Ljava/lang/String;

    .line 60
    invoke-static {v1, v0}, Lcom/google/zxing/client/result/q;->c(Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 63
    iget-object v1, p0, Lcom/google/zxing/client/result/d;->q:[Ljava/lang/String;

    .line 65
    invoke-static {v1, v0}, Lcom/google/zxing/client/result/q;->d([Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 68
    iget-object v1, p0, Lcom/google/zxing/client/result/d;->j:Ljava/lang/String;

    .line 70
    invoke-static {v1, v0}, Lcom/google/zxing/client/result/q;->c(Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 73
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public e()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->l:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public f()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->k:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public g()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->n:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public h()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->h:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public i()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->g:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public j()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->q:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public k()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->i:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public l()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->b:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public m()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->c:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public n()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->j:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public o()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->m:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public p()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->e:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public q()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->f:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public r()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public s()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->o:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public t()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/client/result/d;->p:[Ljava/lang/String;

    .line 3
    return-object v0
.end method
