.class public Lorg/jsoup/nodes/t;
.super Lorg/jsoup/nodes/o;
.source "FormElement.java"


# static fields
.field private static final p:Lorg/jsoup/select/k;


# instance fields
.field private final o:Lorg/jsoup/select/h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lorg/jsoup/internal/l;->g:[Ljava/lang/String;

    .line 3
    const-string v1, ", "

    .line 5
    invoke-static {v0, v1}, Lorg/jsoup/internal/w;->s([Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lorg/jsoup/select/t;->C(Ljava/lang/String;)Lorg/jsoup/select/k;

    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lorg/jsoup/nodes/t;->p:Lorg/jsoup/select/k;

    .line 15
    return-void
.end method

.method public constructor <init>(Lorg/jsoup/parser/t;Ljava/lang/String;Lorg/jsoup/nodes/b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lorg/jsoup/nodes/o;-><init>(Lorg/jsoup/parser/t;Ljava/lang/String;Lorg/jsoup/nodes/b;)V

    .line 4
    new-instance p1, Lorg/jsoup/select/h;

    .line 6
    invoke-direct {p1}, Lorg/jsoup/select/h;-><init>()V

    .line 9
    iput-object p1, p0, Lorg/jsoup/nodes/t;->o:Lorg/jsoup/select/h;

    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic M()Lorg/jsoup/nodes/v;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/t;->n4()Lorg/jsoup/nodes/t;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic N1()Lorg/jsoup/nodes/o;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/t;->n4()Lorg/jsoup/nodes/t;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected O0(Lorg/jsoup/nodes/v;)V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0, p1}, Lorg/jsoup/nodes/v;->O0(Lorg/jsoup/nodes/v;)V

    .line 4
    iget-object v0, p0, Lorg/jsoup/nodes/t;->o:Lorg/jsoup/select/h;

    .line 6
    invoke-virtual {v0, p1}, Lorg/jsoup/select/q;->remove(Ljava/lang/Object;)Z

    .line 9
    return-void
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
    invoke-virtual {p0}, Lorg/jsoup/nodes/t;->n4()Lorg/jsoup/nodes/t;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public m4(Lorg/jsoup/nodes/o;)Lorg/jsoup/nodes/t;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/nodes/t;->o:Lorg/jsoup/select/h;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 6
    return-object p0
.end method

.method public n4()Lorg/jsoup/nodes/t;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lorg/jsoup/nodes/o;->N1()Lorg/jsoup/nodes/o;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lorg/jsoup/nodes/t;

    .line 7
    return-object v0
.end method

.method public p4()Lorg/jsoup/select/h;
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lorg/jsoup/nodes/t;->p:Lorg/jsoup/select/k;

    .line 3
    invoke-virtual {p0, v0}, Lorg/jsoup/nodes/o;->A3(Lorg/jsoup/select/k;)Lorg/jsoup/select/h;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lorg/jsoup/nodes/t;->o:Lorg/jsoup/select/h;

    .line 9
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    :cond_0
    :goto_0
    if-ge v3, v2, :cond_1

    .line 16
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v4

    .line 20
    add-int/lit8 v3, v3, 0x1

    .line 22
    check-cast v4, Lorg/jsoup/nodes/o;

    .line 24
    invoke-virtual {v4}, Lorg/jsoup/nodes/v;->C0()Lorg/jsoup/nodes/f;

    .line 27
    move-result-object v5

    .line 28
    if-eqz v5, :cond_0

    .line 30
    invoke-virtual {v0, v4}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    .line 33
    move-result v5

    .line 34
    if-nez v5, :cond_0

    .line 36
    invoke-virtual {v0, v4}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    return-object v0
.end method

.method public q4()Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lorg/jsoup/a$b;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-virtual {p0}, Lorg/jsoup/nodes/t;->p4()Lorg/jsoup/select/h;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x0

    .line 15
    move v4, v3

    .line 16
    :cond_0
    :goto_0
    if-ge v4, v2, :cond_a

    .line 18
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v5

    .line 22
    add-int/lit8 v4, v4, 0x1

    .line 24
    check-cast v5, Lorg/jsoup/nodes/o;

    .line 26
    invoke-virtual {v5}, Lorg/jsoup/nodes/o;->W3()Lorg/jsoup/parser/t;

    .line 29
    move-result-object v6

    .line 30
    invoke-virtual {v6}, Lorg/jsoup/parser/t;->h()Z

    .line 33
    move-result v6

    .line 34
    if-nez v6, :cond_1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const-string v6, "disabled"

    .line 39
    invoke-virtual {v5, v6}, Lorg/jsoup/nodes/v;->e0(Ljava/lang/String;)Z

    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_2

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const-string v6, "name"

    .line 48
    invoke-virtual {v5, v6}, Lorg/jsoup/nodes/v;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    move-result-object v6

    .line 52
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 55
    move-result v7

    .line 56
    if-nez v7, :cond_3

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    const-string v7, "type"

    .line 61
    invoke-virtual {v5, v7}, Lorg/jsoup/nodes/v;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    move-result-object v7

    .line 65
    const-string v8, "button"

    .line 67
    invoke-virtual {v7, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 70
    move-result v8

    .line 71
    if-nez v8, :cond_0

    .line 73
    const-string v8, "image"

    .line 75
    invoke-virtual {v7, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 78
    move-result v8

    .line 79
    if-eqz v8, :cond_4

    .line 81
    goto :goto_0

    .line 82
    :cond_4
    const-string v8, "select"

    .line 84
    invoke-virtual {v5, v8}, Lorg/jsoup/nodes/v;->o0(Ljava/lang/String;)Z

    .line 87
    move-result v8

    .line 88
    if-eqz v8, :cond_6

    .line 90
    const-string v7, "option[selected]"

    .line 92
    invoke-virtual {v5, v7}, Lorg/jsoup/nodes/o;->z3(Ljava/lang/String;)Lorg/jsoup/select/h;

    .line 95
    move-result-object v7

    .line 96
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 99
    move-result v8

    .line 100
    move v9, v3

    .line 101
    move v10, v9

    .line 102
    :goto_1
    if-ge v10, v8, :cond_5

    .line 104
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 107
    move-result-object v9

    .line 108
    add-int/lit8 v10, v10, 0x1

    .line 110
    check-cast v9, Lorg/jsoup/nodes/o;

    .line 112
    invoke-virtual {v9}, Lorg/jsoup/nodes/o;->g4()Ljava/lang/String;

    .line 115
    move-result-object v9

    .line 116
    invoke-static {v6, v9}, Lorg/jsoup/helper/d$c;->e(Ljava/lang/String;Ljava/lang/String;)Lorg/jsoup/helper/d$c;

    .line 119
    move-result-object v9

    .line 120
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 123
    const/4 v9, 0x1

    .line 124
    goto :goto_1

    .line 125
    :cond_5
    if-nez v9, :cond_0

    .line 127
    const-string v7, "option"

    .line 129
    invoke-virtual {v5, v7}, Lorg/jsoup/nodes/o;->B3(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 132
    move-result-object v5

    .line 133
    if-eqz v5, :cond_0

    .line 135
    invoke-virtual {v5}, Lorg/jsoup/nodes/o;->g4()Ljava/lang/String;

    .line 138
    move-result-object v5

    .line 139
    invoke-static {v6, v5}, Lorg/jsoup/helper/d$c;->e(Ljava/lang/String;Ljava/lang/String;)Lorg/jsoup/helper/d$c;

    .line 142
    move-result-object v5

    .line 143
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 146
    goto/16 :goto_0

    .line 148
    :cond_6
    const-string v8, "checkbox"

    .line 150
    invoke-virtual {v8, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 153
    move-result v8

    .line 154
    if-nez v8, :cond_8

    .line 156
    const-string v8, "radio"

    .line 158
    invoke-virtual {v8, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 161
    move-result v7

    .line 162
    if-eqz v7, :cond_7

    .line 164
    goto :goto_2

    .line 165
    :cond_7
    invoke-virtual {v5}, Lorg/jsoup/nodes/o;->g4()Ljava/lang/String;

    .line 168
    move-result-object v5

    .line 169
    invoke-static {v6, v5}, Lorg/jsoup/helper/d$c;->e(Ljava/lang/String;Ljava/lang/String;)Lorg/jsoup/helper/d$c;

    .line 172
    move-result-object v5

    .line 173
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 176
    goto/16 :goto_0

    .line 178
    :cond_8
    :goto_2
    const-string v7, "checked"

    .line 180
    invoke-virtual {v5, v7}, Lorg/jsoup/nodes/v;->e0(Ljava/lang/String;)Z

    .line 183
    move-result v7

    .line 184
    if-eqz v7, :cond_0

    .line 186
    invoke-virtual {v5}, Lorg/jsoup/nodes/o;->g4()Ljava/lang/String;

    .line 189
    move-result-object v7

    .line 190
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 193
    move-result v7

    .line 194
    if-lez v7, :cond_9

    .line 196
    invoke-virtual {v5}, Lorg/jsoup/nodes/o;->g4()Ljava/lang/String;

    .line 199
    move-result-object v5

    .line 200
    goto :goto_3

    .line 201
    :cond_9
    const-string v5, "on"

    .line 203
    :goto_3
    invoke-static {v6, v5}, Lorg/jsoup/helper/d$c;->e(Ljava/lang/String;Ljava/lang/String;)Lorg/jsoup/helper/d$c;

    .line 206
    move-result-object v5

    .line 207
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 210
    goto/16 :goto_0

    .line 212
    :cond_a
    return-object v0
.end method

.method public r4()Lorg/jsoup/a;
    .locals 3

    .prologue
    .line 1
    const-string v0, "action"

    .line 3
    invoke-virtual {p0, v0}, Lorg/jsoup/nodes/v;->e0(Ljava/lang/String;)Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-virtual {p0, v0}, Lorg/jsoup/nodes/v;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lorg/jsoup/nodes/o;->q()Ljava/lang/String;

    .line 17
    move-result-object v0

    .line 18
    :goto_0
    const-string v1, "Could not determine a form action URL for submit. Ensure you set a base URI when parsing."

    .line 20
    invoke-static {v0, v1}, Lorg/jsoup/helper/k;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    const-string v1, "method"

    .line 25
    invoke-virtual {p0, v1}, Lorg/jsoup/nodes/v;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    move-result-object v1

    .line 29
    const-string v2, "POST"

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 37
    sget-object v1, Lorg/jsoup/a$c;->POST:Lorg/jsoup/a$c;

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    sget-object v1, Lorg/jsoup/a$c;->GET:Lorg/jsoup/a$c;

    .line 42
    :goto_1
    invoke-virtual {p0}, Lorg/jsoup/nodes/v;->C0()Lorg/jsoup/nodes/f;

    .line 45
    move-result-object v2

    .line 46
    if-eqz v2, :cond_2

    .line 48
    invoke-virtual {v2}, Lorg/jsoup/nodes/f;->r4()Lorg/jsoup/a;

    .line 51
    move-result-object v2

    .line 52
    invoke-interface {v2}, Lorg/jsoup/a;->I()Lorg/jsoup/a;

    .line 55
    move-result-object v2

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    new-instance v2, Lorg/jsoup/helper/d;

    .line 59
    invoke-direct {v2}, Lorg/jsoup/helper/d;-><init>()V

    .line 62
    :goto_2
    invoke-interface {v2, v0}, Lorg/jsoup/a;->s(Ljava/lang/String;)Lorg/jsoup/a;

    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p0}, Lorg/jsoup/nodes/t;->q4()Ljava/util/List;

    .line 69
    move-result-object v2

    .line 70
    invoke-interface {v0, v2}, Lorg/jsoup/a;->H(Ljava/util/Collection;)Lorg/jsoup/a;

    .line 73
    move-result-object v0

    .line 74
    invoke-interface {v0, v1}, Lorg/jsoup/a;->r(Lorg/jsoup/a$c;)Lorg/jsoup/a;

    .line 77
    move-result-object v0

    .line 78
    return-object v0
.end method
