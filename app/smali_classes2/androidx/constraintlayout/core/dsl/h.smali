.class public Landroidx/constraintlayout/core/dsl/h;
.super Ljava/lang/Object;
.source "Helper.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/dsl/h$a;,
        Landroidx/constraintlayout/core/dsl/h$b;
    }
.end annotation


# static fields
.field protected static final e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/constraintlayout/core/dsl/c$f;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field protected static final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/constraintlayout/core/dsl/h$b;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field protected final a:Ljava/lang/String;

.field protected b:Landroidx/constraintlayout/core/dsl/h$a;

.field protected c:Ljava/lang/String;

.field protected d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    sput-object v0, Landroidx/constraintlayout/core/dsl/h;->e:Ljava/util/Map;

    .line 8
    sget-object v1, Landroidx/constraintlayout/core/dsl/c$f;->LEFT:Landroidx/constraintlayout/core/dsl/c$f;

    .line 10
    const-string v2, "\'left\'"

    .line 12
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    sget-object v1, Landroidx/constraintlayout/core/dsl/c$f;->RIGHT:Landroidx/constraintlayout/core/dsl/c$f;

    .line 17
    const-string v2, "\'right\'"

    .line 19
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    sget-object v1, Landroidx/constraintlayout/core/dsl/c$f;->TOP:Landroidx/constraintlayout/core/dsl/c$f;

    .line 24
    const-string v2, "\'top\'"

    .line 26
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    sget-object v1, Landroidx/constraintlayout/core/dsl/c$f;->BOTTOM:Landroidx/constraintlayout/core/dsl/c$f;

    .line 31
    const-string v2, "\'bottom\'"

    .line 33
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    sget-object v1, Landroidx/constraintlayout/core/dsl/c$f;->START:Landroidx/constraintlayout/core/dsl/c$f;

    .line 38
    const-string v2, "\'start\'"

    .line 40
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    sget-object v1, Landroidx/constraintlayout/core/dsl/c$f;->END:Landroidx/constraintlayout/core/dsl/c$f;

    .line 45
    const-string v2, "\'end\'"

    .line 47
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    sget-object v1, Landroidx/constraintlayout/core/dsl/c$f;->BASELINE:Landroidx/constraintlayout/core/dsl/c$f;

    .line 52
    const-string v2, "\'baseline\'"

    .line 54
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    new-instance v0, Ljava/util/HashMap;

    .line 59
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 62
    sput-object v0, Landroidx/constraintlayout/core/dsl/h;->f:Ljava/util/Map;

    .line 64
    sget-object v1, Landroidx/constraintlayout/core/dsl/h$b;->VERTICAL_GUIDELINE:Landroidx/constraintlayout/core/dsl/h$b;

    .line 66
    const-string v2, "vGuideline"

    .line 68
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    sget-object v1, Landroidx/constraintlayout/core/dsl/h$b;->HORIZONTAL_GUIDELINE:Landroidx/constraintlayout/core/dsl/h$b;

    .line 73
    const-string v2, "hGuideline"

    .line 75
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    sget-object v1, Landroidx/constraintlayout/core/dsl/h$b;->VERTICAL_CHAIN:Landroidx/constraintlayout/core/dsl/h$b;

    .line 80
    const-string v2, "vChain"

    .line 82
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    sget-object v1, Landroidx/constraintlayout/core/dsl/h$b;->HORIZONTAL_CHAIN:Landroidx/constraintlayout/core/dsl/h$b;

    .line 87
    const-string v2, "hChain"

    .line 89
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    sget-object v1, Landroidx/constraintlayout/core/dsl/h$b;->BARRIER:Landroidx/constraintlayout/core/dsl/h$b;

    .line 94
    const-string v2, "barrier"

    .line 96
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroidx/constraintlayout/core/dsl/h$a;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/h;->b:Landroidx/constraintlayout/core/dsl/h$a;

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/h;->d:Ljava/util/Map;

    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/h;->a:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Landroidx/constraintlayout/core/dsl/h;->b:Landroidx/constraintlayout/core/dsl/h$a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroidx/constraintlayout/core/dsl/h$a;Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/h;->b:Landroidx/constraintlayout/core/dsl/h$a;

    .line 8
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/h;->d:Ljava/util/Map;

    .line 9
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/h;->a:Ljava/lang/String;

    .line 10
    iput-object p2, p0, Landroidx/constraintlayout/core/dsl/h;->b:Landroidx/constraintlayout/core/dsl/h$a;

    .line 11
    iput-object p3, p0, Landroidx/constraintlayout/core/dsl/h;->c:Ljava/lang/String;

    .line 12
    invoke-virtual {p0}, Landroidx/constraintlayout/core/dsl/h;->b()Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/h;->d:Ljava/util/Map;

    return-void
.end method

.method public static f([Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    new-instance p0, Landroidx/constraintlayout/core/dsl/a;

    .line 3
    const-string v0, "abc"

    .line 5
    const-string v1, "[\'a1\', \'b2\']"

    .line 7
    invoke-direct {p0, v0, v1}, Landroidx/constraintlayout/core/dsl/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 12
    invoke-virtual {p0}, Landroidx/constraintlayout/core/dsl/h;->toString()Ljava/lang/String;

    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {v0, p0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 19
    return-void
.end method


# virtual methods
.method public a(Ljava/util/Map;Ljava/lang/StringBuilder;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/StringBuilder;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/lang/String;

    .line 28
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    const-string v2, ":"

    .line 33
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Ljava/lang/String;

    .line 42
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    const-string v1, ",\n"

    .line 47
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    :goto_1
    return-void
.end method

.method public b()Ljava/util/Map;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/h;->c:Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_9

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto/16 :goto_3

    .line 13
    :cond_0
    new-instance v0, Ljava/util/HashMap;

    .line 15
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    const-string v2, ""

    .line 25
    const/4 v3, 0x0

    .line 26
    move-object v5, v2

    .line 27
    move v4, v3

    .line 28
    move v6, v4

    .line 29
    move v7, v6

    .line 30
    :goto_0
    iget-object v8, p0, Landroidx/constraintlayout/core/dsl/h;->c:Ljava/lang/String;

    .line 32
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 35
    move-result v8

    .line 36
    if-ge v4, v8, :cond_8

    .line 38
    iget-object v8, p0, Landroidx/constraintlayout/core/dsl/h;->c:Ljava/lang/String;

    .line 40
    invoke-virtual {v8, v4}, Ljava/lang/String;->charAt(I)C

    .line 43
    move-result v8

    .line 44
    const/16 v9, 0x3a

    .line 46
    if-ne v8, v9, :cond_1

    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object v5

    .line 52
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 55
    goto :goto_2

    .line 56
    :cond_1
    const/16 v9, 0x2c

    .line 58
    if-ne v8, v9, :cond_2

    .line 60
    if-nez v6, :cond_2

    .line 62
    if-nez v7, :cond_2

    .line 64
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    move-result-object v8

    .line 68
    invoke-virtual {v0, v5, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 74
    move-object v5, v2

    .line 75
    goto :goto_2

    .line 76
    :cond_2
    const/16 v9, 0x20

    .line 78
    if-eq v8, v9, :cond_7

    .line 80
    const/16 v9, 0x5b

    .line 82
    if-eq v8, v9, :cond_6

    .line 84
    const/16 v9, 0x5d

    .line 86
    if-eq v8, v9, :cond_5

    .line 88
    const/16 v9, 0x7b

    .line 90
    if-eq v8, v9, :cond_4

    .line 92
    const/16 v9, 0x7d

    .line 94
    if-eq v8, v9, :cond_3

    .line 96
    goto :goto_1

    .line 97
    :cond_3
    add-int/lit8 v7, v7, -0x1

    .line 99
    goto :goto_1

    .line 100
    :cond_4
    add-int/lit8 v7, v7, 0x1

    .line 102
    goto :goto_1

    .line 103
    :cond_5
    add-int/lit8 v6, v6, -0x1

    .line 105
    goto :goto_1

    .line 106
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 108
    :goto_1
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 111
    :cond_7
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 113
    goto :goto_0

    .line 114
    :cond_8
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v0, v5, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    return-object v0

    .line 122
    :cond_9
    :goto_3
    const/4 v0, 0x0

    .line 123
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/h;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/h;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public e()Landroidx/constraintlayout/core/dsl/h$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/h;->b:Landroidx/constraintlayout/core/dsl/h$a;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    iget-object v2, p0, Landroidx/constraintlayout/core/dsl/h;->a:Ljava/lang/String;

    .line 10
    const-string v3, ":{\n"

    .line 12
    invoke-static {v1, v2, v3}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/h;->b:Landroidx/constraintlayout/core/dsl/h$a;

    .line 21
    if-eqz v1, :cond_0

    .line 23
    const-string v1, "type:\'"

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/h;->b:Landroidx/constraintlayout/core/dsl/h$a;

    .line 30
    iget-object v1, v1, Landroidx/constraintlayout/core/dsl/h$a;->a:Ljava/lang/String;

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    const-string v1, "\',\n"

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/h;->d:Ljava/util/Map;

    .line 42
    if-eqz v1, :cond_1

    .line 44
    invoke-virtual {p0, v1, v0}, Landroidx/constraintlayout/core/dsl/h;->a(Ljava/util/Map;Ljava/lang/StringBuilder;)V

    .line 47
    :cond_1
    const-string v1, "},\n"

    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    move-result-object v0

    .line 56
    return-object v0
.end method
