.class public Lba/b;
.super Ljava/lang/Object;
.source "KeyGenerate.java"

# interfaces
.implements Lcom/sand/common/KeyInterFace;


# static fields
.field public static c:Ljava/lang/String;

.field public static d:Ljava/lang/String;


# instance fields
.field private a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/sand/common/Key;",
            ">;"
        }
    .end annotation
.end field

.field private b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/sand/common/Key;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Lba/b;->a:Ljava/util/ArrayList;

    .line 11
    new-instance v1, Lcom/sand/common/CreateKey;

    .line 13
    invoke-direct {v1}, Lcom/sand/common/CreateKey;-><init>()V

    .line 16
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 19
    iget-object v0, p0, Lba/b;->a:Ljava/util/ArrayList;

    .line 21
    new-instance v1, Lcom/sand/common/GenerateKey;

    .line 23
    invoke-direct {v1}, Lcom/sand/common/GenerateKey;-><init>()V

    .line 26
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    iget-object v0, p0, Lba/b;->a:Ljava/util/ArrayList;

    .line 31
    new-instance v1, Lcom/sand/common/BuildKey;

    .line 33
    invoke-direct {v1}, Lcom/sand/common/BuildKey;-><init>()V

    .line 36
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    iget-object v0, p0, Lba/b;->a:Ljava/util/ArrayList;

    .line 41
    new-instance v1, Lcom/sand/common/MakeKey;

    .line 43
    invoke-direct {v1}, Lcom/sand/common/MakeKey;-><init>()V

    .line 46
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    new-instance v0, Ljava/util/ArrayList;

    .line 51
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 54
    iput-object v0, p0, Lba/b;->b:Ljava/util/ArrayList;

    .line 56
    new-instance v1, Lcom/sand/common/CreateKey;

    .line 58
    invoke-direct {v1}, Lcom/sand/common/CreateKey;-><init>()V

    .line 61
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    iget-object v0, p0, Lba/b;->b:Ljava/util/ArrayList;

    .line 66
    new-instance v1, Lcom/sand/common/GenerateKey;

    .line 68
    invoke-direct {v1}, Lcom/sand/common/GenerateKey;-><init>()V

    .line 71
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    iget-object v0, p0, Lba/b;->b:Ljava/util/ArrayList;

    .line 76
    new-instance v1, Lcom/sand/common/BuildKey;

    .line 78
    invoke-direct {v1}, Lcom/sand/common/BuildKey;-><init>()V

    .line 81
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 84
    iget-object v0, p0, Lba/b;->b:Ljava/util/ArrayList;

    .line 86
    new-instance v1, Lcom/sand/common/MakeKey;

    .line 88
    invoke-direct {v1}, Lcom/sand/common/MakeKey;-><init>()V

    .line 91
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 94
    return-void
.end method


# virtual methods
.method public buildBizKey()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object v1, p0, Lba/b;->b:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    move v4, v3

    .line 14
    :goto_0
    if-ge v4, v2, :cond_1

    .line 16
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v5

    .line 20
    add-int/lit8 v4, v4, 0x1

    .line 22
    check-cast v5, Lcom/sand/common/Key;

    .line 24
    invoke-interface {v5}, Lcom/sand/common/Key;->getBizKey()Ljava/lang/String;

    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    const/4 v5, 0x3

    .line 32
    if-ge v3, v5, :cond_0

    .line 34
    const-string v5, " "

    .line 36
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Lcom/sand/common/SandPrivateCryptoHelper;->checksum(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Lba/b;->d:Ljava/lang/String;

    .line 52
    return-void
.end method

.method public buildKey()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object v1, p0, Lba/b;->a:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    move v4, v3

    .line 14
    :goto_0
    if-ge v4, v2, :cond_1

    .line 16
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v5

    .line 20
    add-int/lit8 v4, v4, 0x1

    .line 22
    check-cast v5, Lcom/sand/common/Key;

    .line 24
    invoke-interface {v5}, Lcom/sand/common/Key;->getKey()Ljava/lang/String;

    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    const/4 v5, 0x3

    .line 32
    if-ge v3, v5, :cond_0

    .line 34
    const-string v5, " "

    .line 36
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Lcom/sand/common/SandPrivateCryptoHelper;->checksum(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Lba/b;->c:Ljava/lang/String;

    .line 52
    return-void
.end method

.method public getBizKey()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lba/b;->d:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p0}, Lba/b;->buildBizKey()V

    .line 12
    :cond_0
    sget-object v0, Lba/b;->d:Ljava/lang/String;

    .line 14
    return-object v0
.end method

.method public getKey()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lba/b;->c:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p0}, Lba/b;->buildKey()V

    .line 12
    :cond_0
    sget-object v0, Lba/b;->c:Ljava/lang/String;

    .line 14
    return-object v0
.end method
