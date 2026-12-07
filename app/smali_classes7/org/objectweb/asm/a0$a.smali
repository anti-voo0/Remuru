.class Lorg/objectweb/asm/a0$a;
.super Lorg/objectweb/asm/z;
.source "SymbolTable.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/objectweb/asm/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# instance fields
.field final C:I

.field D:Lorg/objectweb/asm/a0$a;


# direct methods
.method constructor <init>(IIJI)V
    .locals 8

    .prologue
    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move-wide v6, p3

    .line 9
    invoke-direct/range {v0 .. v7}, Lorg/objectweb/asm/z;-><init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 10
    iput p5, v0, Lorg/objectweb/asm/a0$a;->C:I

    return-void
.end method

.method constructor <init>(IILjava/lang/String;I)V
    .locals 8

    .prologue
    const/4 v4, 0x0

    const-wide/16 v6, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move-object v5, p3

    .line 3
    invoke-direct/range {v0 .. v7}, Lorg/objectweb/asm/z;-><init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 4
    iput p4, v0, Lorg/objectweb/asm/a0$a;->C:I

    return-void
.end method

.method constructor <init>(IILjava/lang/String;JI)V
    .locals 8

    .prologue
    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move-object v5, p3

    move-wide v6, p4

    .line 5
    invoke-direct/range {v0 .. v7}, Lorg/objectweb/asm/z;-><init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 6
    iput p6, v0, Lorg/objectweb/asm/a0$a;->C:I

    return-void
.end method

.method constructor <init>(IILjava/lang/String;Ljava/lang/String;I)V
    .locals 8

    .prologue
    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move-object v4, p3

    move-object v5, p4

    .line 7
    invoke-direct/range {v0 .. v7}, Lorg/objectweb/asm/z;-><init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 8
    iput p5, v0, Lorg/objectweb/asm/a0$a;->C:I

    return-void
.end method

.method constructor <init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Lorg/objectweb/asm/z;-><init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    move-object p1, p0

    .line 2
    iput p8, p1, Lorg/objectweb/asm/a0$a;->C:I

    return-void
.end method
