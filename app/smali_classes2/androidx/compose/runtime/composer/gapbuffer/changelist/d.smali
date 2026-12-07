.class public final Landroidx/compose/runtime/composer/gapbuffer/changelist/d;
.super Landroidx/compose/runtime/composer/gapbuffer/changelist/n;
.source "FixupList.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFixupList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FixupList.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/FixupList\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations\n+ 4 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$InsertNodeFixup\n+ 5 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations$WriteScope\n+ 6 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$PostInsertNodeFixup\n+ 7 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateNode\n*L\n1#1,96:1\n1395#2,4:97\n1395#2,4:138\n204#3,2:101\n360#3:114\n357#3:115\n207#3,2:118\n204#3,2:120\n360#3:132\n357#3:133\n207#3,2:136\n204#3,2:142\n207#3,2:146\n703#4:103\n706#4:104\n709#4:117\n371#5,9:105\n380#5:116\n371#5,9:123\n380#5:134\n746#6:122\n749#6:135\n546#7:144\n549#7:145\n*S KotlinDebug\n*F\n+ 1 FixupList.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/FixupList\n*L\n47#1:97,4\n73#1:138,4\n60#1:101,2\n62#1:114\n62#1:115\n60#1:118,2\n66#1:120,2\n67#1:132\n67#1:133\n66#1:136,2\n80#1:142,2\n80#1:146,2\n61#1:103\n62#1:104\n63#1:117\n62#1:105,9\n62#1:116\n67#1:123,9\n67#1:134\n67#1:122\n68#1:135\n81#1:144\n83#1:145\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\u0003J3\u0010\u0012\u001a\u00020\u00082\n\u0010\u000b\u001a\u0006\u0012\u0002\u0008\u00030\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J-\u0010\u001b\u001a\u00020\u00082\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u001d\u0010\u0003J@\u0010$\u001a\u00020\u0008\"\u0004\u0008\u0000\u0010\u001e\"\u0004\u0008\u0001\u0010\u001f2\u0006\u0010 \u001a\u00028\u00002\u001d\u0010#\u001a\u0019\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00080!\u00a2\u0006\u0002\u0008\"\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010(\u001a\u00020&2\u0006\u0010\'\u001a\u00020&H\u0016\u00a2\u0006\u0004\u0008(\u0010)R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0014\u0010.\u001a\u00020*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010,R\u0011\u00101\u001a\u00020\u00178F\u00a2\u0006\u0006\u001a\u0004\u0008/\u00100\u00a8\u00062"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/d;",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/n;",
        "<init>",
        "()V",
        "",
        "h",
        "()Z",
        "i",
        "",
        "c",
        "Landroidx/compose/runtime/h;",
        "applier",
        "Landroidx/compose/runtime/composer/gapbuffer/q;",
        "slots",
        "Le0/e;",
        "rememberManager",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;",
        "errorContext",
        "f",
        "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V",
        "Lkotlin/Function0;",
        "",
        "factory",
        "",
        "insertIndex",
        "Landroidx/compose/runtime/composer/gapbuffer/e;",
        "groupAnchor",
        "d",
        "(Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/composer/gapbuffer/e;)V",
        "e",
        "V",
        "T",
        "value",
        "Lkotlin/Function2;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "j",
        "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V",
        "",
        "linePrefix",
        "a",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/m;",
        "b",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/m;",
        "operations",
        "pendingOperations",
        "g",
        "()I",
        "size",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFixupList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FixupList.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/FixupList\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations\n+ 4 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$InsertNodeFixup\n+ 5 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations$WriteScope\n+ 6 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$PostInsertNodeFixup\n+ 7 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateNode\n*L\n1#1,96:1\n1395#2,4:97\n1395#2,4:138\n204#3,2:101\n360#3:114\n357#3:115\n207#3,2:118\n204#3,2:120\n360#3:132\n357#3:133\n207#3,2:136\n204#3,2:142\n207#3,2:146\n703#4:103\n706#4:104\n709#4:117\n371#5,9:105\n380#5:116\n371#5,9:123\n380#5:134\n746#6:122\n749#6:135\n546#7:144\n549#7:145\n*S KotlinDebug\n*F\n+ 1 FixupList.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/FixupList\n*L\n47#1:97,4\n73#1:138,4\n60#1:101,2\n62#1:114\n62#1:115\n60#1:118,2\n66#1:120,2\n67#1:132\n67#1:133\n66#1:136,2\n80#1:142,2\n80#1:146,2\n61#1:103\n62#1:104\n63#1:117\n62#1:105,9\n62#1:116\n67#1:123,9\n67#1:134\n67#1:122\n68#1:135\n81#1:144\n83#1:145\n*E\n"
    }
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field private final b:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/n;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 6
    invoke-direct {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 11
    new-instance v0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 13
    invoke-direct {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->c:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 18
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljava/lang/String;
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    const-string v2, "FixupList instance containing "

    .line 10
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 15
    iget v2, v2, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->c:I

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    const-string v2, " operations"

    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 35
    move-result v1

    .line 36
    if-lez v1, :cond_0

    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    const-string v2, ":\n"

    .line 42
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 47
    invoke-virtual {v2, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    move-result-object p1

    .line 65
    return-object p1
.end method

.method public final c()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->c:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->i()V

    .line 6
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->i()V

    .line 11
    return-void
.end method

.method public final d(Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/composer/gapbuffer/e;)V
    .locals 6
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/composer/gapbuffer/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Ljava/lang/Object;",
            ">;I",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 3
    sget-object v1, Landroidx/compose/runtime/composer/gapbuffer/changelist/e$o;->d:Landroidx/compose/runtime/composer/gapbuffer/changelist/e$o;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->F(Landroidx/compose/runtime/composer/gapbuffer/changelist/e;)V

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, v1, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;->j(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;)V

    .line 12
    iget-object p1, v0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->d:[I

    .line 14
    iget v2, v0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->e:I

    .line 16
    iget-object v3, v0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->b:[Landroidx/compose/runtime/composer/gapbuffer/changelist/e;

    .line 18
    iget v4, v0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->c:I

    .line 20
    const/4 v5, 0x1

    .line 21
    sub-int/2addr v4, v5

    .line 22
    aget-object v3, v3, v4

    .line 24
    invoke-virtual {v3}, Landroidx/compose/runtime/composer/gapbuffer/changelist/e;->d()I

    .line 27
    move-result v3

    .line 28
    sub-int/2addr v2, v3

    .line 29
    aput p2, p1, v2

    .line 31
    invoke-static {v0, v5, p3}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;->j(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;)V

    .line 34
    iget-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->c:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 36
    sget-object v0, Landroidx/compose/runtime/composer/gapbuffer/changelist/e$u;->d:Landroidx/compose/runtime/composer/gapbuffer/changelist/e$u;

    .line 38
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->F(Landroidx/compose/runtime/composer/gapbuffer/changelist/e;)V

    .line 41
    iget-object v0, p1, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->d:[I

    .line 43
    iget v2, p1, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->e:I

    .line 45
    iget-object v3, p1, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->b:[Landroidx/compose/runtime/composer/gapbuffer/changelist/e;

    .line 47
    iget v4, p1, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->c:I

    .line 49
    sub-int/2addr v4, v5

    .line 50
    aget-object v3, v3, v4

    .line 52
    invoke-virtual {v3}, Landroidx/compose/runtime/composer/gapbuffer/changelist/e;->d()I

    .line 55
    move-result v3

    .line 56
    sub-int/2addr v2, v3

    .line 57
    aput p2, v0, v2

    .line 59
    invoke-static {p1, v1, p3}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;->j(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;)V

    .line 62
    return-void
.end method

.method public final e()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->c:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->z()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const-string v0, "Cannot end node insertion, there are no pending operations that can be realized."

    .line 11
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->c:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 16
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 18
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->C(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)V

    .line 21
    return-void
.end method

.method public final f(Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/composer/gapbuffer/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Le0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/composer/gapbuffer/changelist/h;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/h<",
            "*>;",
            "Landroidx/compose/runtime/composer/gapbuffer/q;",
            "Le0/e;",
            "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->c:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->y()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const-string v0, "FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?"

    .line 11
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 16
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->s(Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V

    .line 19
    return-void
.end method

.method public final g()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 3
    iget v0, v0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->c:I

    .line 5
    return v0
.end method

.method public final h()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->y()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final i()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->z()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final j(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    .locals 2
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            "T:",
            "Ljava/lang/Object;",
            ">(TV;",
            "Lkotlin/jvm/functions/Function2<",
            "-TT;-TV;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/d;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 3
    sget-object v1, Landroidx/compose/runtime/composer/gapbuffer/changelist/e$i0;->d:Landroidx/compose/runtime/composer/gapbuffer/changelist/e$i0;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->F(Landroidx/compose/runtime/composer/gapbuffer/changelist/e;)V

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, v1, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;->j(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;)V

    .line 12
    const-string p1, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>"

    .line 14
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-static {p2, p1}, Lkotlin/jvm/internal/TypeIntrinsics;->q(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 21
    check-cast p2, Lkotlin/jvm/functions/Function2;

    .line 23
    const/4 p1, 0x1

    .line 24
    invoke-static {v0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;->j(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;)V

    .line 27
    return-void
.end method
