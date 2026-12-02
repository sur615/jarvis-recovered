.class public final LI1/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX1/c;


# instance fields
.field public final synthetic b:I

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LC2/p;Ljava/lang/String;LC2/n;LK2/l;Ljava/util/Map;)V
    .locals 0

    const/4 p4, 0x1

    iput p4, p0, LI1/g;->b:I

    const-string p4, "url"

    invoke-static {p4, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p4, "method"

    invoke-static {p4, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LI1/g;->c:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, LI1/g;->d:Ljava/lang/Object;

    .line 4
    iput-object p3, p0, LI1/g;->e:Ljava/lang/Object;

    .line 5
    iput-object p5, p0, LI1/g;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/jarvis/assistant/data/memory/MemoryDatabase_Impl;)V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, LI1/g;->b:I

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    iput-object p1, p0, LI1/g;->c:Ljava/lang/Object;

    .line 13
    new-instance v0, LI1/c;

    .line 14
    invoke-direct {v0, p1}, Landroidx/room/EntityInsertionAdapter;-><init>(Landroidx/room/RoomDatabase;)V

    .line 15
    iput-object v0, p0, LI1/g;->d:Ljava/lang/Object;

    .line 16
    new-instance v0, LI1/d;

    const/4 v1, 0x0

    .line 17
    invoke-direct {v0, p1, v1}, LI1/d;-><init>(Landroidx/room/RoomDatabase;I)V

    .line 18
    new-instance v0, LI1/d;

    const/4 v1, 0x1

    .line 19
    invoke-direct {v0, p1, v1}, LI1/d;-><init>(Landroidx/room/RoomDatabase;I)V

    .line 20
    iput-object v0, p0, LI1/g;->e:Ljava/lang/Object;

    .line 21
    new-instance v0, LI1/e;

    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, p1, v1}, LI1/e;-><init>(Landroidx/room/RoomDatabase;I)V

    .line 23
    iput-object v0, p0, LI1/g;->f:Ljava/lang/Object;

    .line 24
    new-instance v0, LI1/e;

    const/4 v1, 0x1

    .line 25
    invoke-direct {v0, p1, v1}, LI1/e;-><init>(Landroidx/room/RoomDatabase;I)V

    .line 26
    iput-object v0, p0, LI1/g;->g:Ljava/lang/Object;

    .line 27
    new-instance v0, LI1/e;

    const/4 v1, 0x2

    .line 28
    invoke-direct {v0, p1, v1}, LI1/e;-><init>(Landroidx/room/RoomDatabase;I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LI1/g;->b:I

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    iput-object p1, p0, LI1/g;->c:Ljava/lang/Object;

    .line 32
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    iput-object p2, p0, LI1/g;->d:Ljava/lang/Object;

    .line 34
    iput-object p3, p0, LI1/g;->e:Ljava/lang/Object;

    .line 35
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    iput-object p4, p0, LI1/g;->f:Ljava/lang/Object;

    .line 37
    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "-"

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 38
    iput-object p1, p0, LI1/g;->g:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/d;LQ1/J;LQ1/J;LQ1/J;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LI1/g;->b:I

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, LI1/g;->c:Ljava/lang/Object;

    .line 8
    iput-object p2, p0, LI1/g;->d:Ljava/lang/Object;

    .line 9
    iput-object p3, p0, LI1/g;->e:Ljava/lang/Object;

    .line 10
    iput-object p4, p0, LI1/g;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a()LB/j;
    .locals 3

    new-instance v0, LB/j;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v1, v0, LB/j;->e:Ljava/lang/Object;

    iget-object v1, p0, LI1/g;->c:Ljava/lang/Object;

    check-cast v1, LC2/p;

    iput-object v1, v0, LB/j;->b:Ljava/lang/Object;

    iget-object v1, p0, LI1/g;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iput-object v1, v0, LB/j;->c:Ljava/lang/Object;

    iget-object v1, p0, LI1/g;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2, v1}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    move-object v1, v2

    :goto_0
    iput-object v1, v0, LB/j;->e:Ljava/lang/Object;

    iget-object v1, p0, LI1/g;->e:Ljava/lang/Object;

    check-cast v1, LC2/n;

    invoke-virtual {v1}, LC2/n;->h()LC2/m;

    move-result-object v1

    iput-object v1, v0, LB/j;->d:Ljava/lang/Object;

    return-object v0
.end method

.method public getValue()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LI1/g;->g:Ljava/lang/Object;

    check-cast v0, Landroidx/lifecycle/d0;

    if-nez v0, :cond_0

    iget-object v0, p0, LI1/g;->d:Ljava/lang/Object;

    check-cast v0, LQ1/J;

    iget-object v0, v0, LQ1/J;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-virtual {v0}, Lb/o;->d()Landroidx/lifecycle/h0;

    move-result-object v0

    iget-object v1, p0, LI1/g;->e:Ljava/lang/Object;

    check-cast v1, LQ1/J;

    invoke-virtual {v1}, LQ1/J;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/lifecycle/f0;

    iget-object v2, p0, LI1/g;->f:Ljava/lang/Object;

    check-cast v2, LQ1/J;

    iget-object v2, v2, LQ1/J;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-virtual {v2}, Lb/o;->a()Lg0/c;

    move-result-object v2

    const-string v3, "factory"

    invoke-static {v3, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v3, Landroidx/lifecycle/J;

    invoke-direct {v3, v0, v1, v2}, Landroidx/lifecycle/J;-><init>(Landroidx/lifecycle/h0;Landroidx/lifecycle/f0;Lg0/b;)V

    iget-object v0, p0, LI1/g;->c:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/internal/d;

    invoke-virtual {v3, v0}, Landroidx/lifecycle/J;->a(Lkotlin/jvm/internal/d;)Landroidx/lifecycle/d0;

    move-result-object v0

    iput-object v0, p0, LI1/g;->g:Ljava/lang/Object;

    :cond_0
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget v0, p0, LI1/g;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "FontRequest {mProviderAuthority: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LI1/g;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", mProviderPackage: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, LI1/g;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", mQuery: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, LI1/g;->e:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", mCertificates:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    iget-object v3, p0, LI1/g;->f:Ljava/lang/Object;

    check-cast v3, Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    if-ge v2, v4, :cond_1

    const-string v4, " ["

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    move v4, v1

    :goto_1
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    if-ge v4, v5, :cond_0

    const-string v5, " \""

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [B

    invoke-static {v5, v1}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\""

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_0
    const-string v3, " ]"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const-string v1, "}mCertificatesArray: 0"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Request{method="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LI1/g;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", url="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LI1/g;->c:Ljava/lang/Object;

    check-cast v1, LC2/p;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LI1/g;->e:Ljava/lang/Object;

    check-cast v1, LC2/n;

    invoke-virtual {v1}, LC2/n;->size()I

    move-result v2

    if-eqz v2, :cond_5

    const-string v2, ", headers=["

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, v2, 0x1

    if-ltz v2, :cond_3

    check-cast v3, LX1/d;

    iget-object v5, v3, LX1/d;->b:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v3, v3, LX1/d;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    if-lez v2, :cond_2

    const-string v2, ", "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_2
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x3a

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move v2, v4

    goto :goto_2

    :cond_3
    invoke-static {}, LY1/j;->j0()V

    const/4 v0, 0x0

    throw v0

    :cond_4
    const/16 v1, 0x5d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_5
    iget-object v1, p0, LI1/g;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_6

    const-string v2, ", tags="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :cond_6
    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "StringBuilder().apply(builderAction).toString()"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
