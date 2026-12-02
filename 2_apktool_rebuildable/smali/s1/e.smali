.class public final Ls1/e;
.super Lp1/p;
.source "SourceFile"


# instance fields
.field public final a:Ls1/n;

.field public final b:Ls1/n;

.field public final c:Lr1/n;

.field public final synthetic d:Ls1/c;


# direct methods
.method public constructor <init>(Ls1/c;Lp1/d;Ljava/lang/reflect/Type;Lp1/p;Ljava/lang/reflect/Type;Lp1/p;Lr1/n;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls1/e;->d:Ls1/c;

    new-instance p1, Ls1/n;

    invoke-direct {p1, p2, p4, p3}, Ls1/n;-><init>(Lp1/d;Lp1/p;Ljava/lang/reflect/Type;)V

    iput-object p1, p0, Ls1/e;->a:Ls1/n;

    new-instance p1, Ls1/n;

    invoke-direct {p1, p2, p6, p5}, Ls1/n;-><init>(Lp1/d;Lp1/p;Ljava/lang/reflect/Type;)V

    iput-object p1, p0, Ls1/e;->b:Ls1/n;

    iput-object p7, p0, Ls1/e;->c:Lr1/n;

    return-void
.end method


# virtual methods
.method public final a(Lx1/a;)Ljava/lang/Object;
    .locals 7

    invoke-virtual {p1}, Lx1/a;->B()I

    move-result v0

    const/16 v1, 0x9

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, Lx1/a;->x()V

    const/4 p1, 0x0

    goto/16 :goto_4

    :cond_0
    iget-object v2, p0, Ls1/e;->c:Lr1/n;

    invoke-interface {v2}, Lr1/n;->i()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map;

    iget-object v3, p0, Ls1/e;->b:Ls1/n;

    iget-object v4, p0, Ls1/e;->a:Ls1/n;

    const/4 v5, 0x1

    iget-object v3, v3, Ls1/n;->c:Ljava/lang/Object;

    check-cast v3, Lp1/p;

    iget-object v4, v4, Ls1/n;->c:Ljava/lang/Object;

    check-cast v4, Lp1/p;

    const-string v6, "duplicate key: "

    if-ne v0, v5, :cond_3

    invoke-virtual {p1}, Lx1/a;->a()V

    :goto_0
    invoke-virtual {p1}, Lx1/a;->o()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Lx1/a;->a()V

    invoke-virtual {v4, p1}, Lp1/p;->a(Lx1/a;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, p1}, Lp1/p;->a(Lx1/a;)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_1

    invoke-virtual {p1}, Lx1/a;->k()V

    goto :goto_0

    :cond_1
    new-instance p1, Lp1/g;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-virtual {p1}, Lx1/a;->k()V

    goto/16 :goto_3

    :cond_3
    invoke-virtual {p1}, Lx1/a;->b()V

    :goto_1
    invoke-virtual {p1}, Lx1/a;->o()Z

    move-result v0

    if-eqz v0, :cond_9

    sget-object v0, Lj0/d;->c:Lj0/d;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p1, Lx1/a;->i:I

    if-nez v0, :cond_4

    invoke-virtual {p1}, Lx1/a;->g()I

    move-result v0

    :cond_4
    const/16 v5, 0xd

    if-ne v0, v5, :cond_5

    iput v1, p1, Lx1/a;->i:I

    goto :goto_2

    :cond_5
    const/16 v5, 0xc

    if-ne v0, v5, :cond_6

    const/16 v0, 0x8

    iput v0, p1, Lx1/a;->i:I

    goto :goto_2

    :cond_6
    const/16 v5, 0xe

    if-ne v0, v5, :cond_8

    const/16 v0, 0xa

    iput v0, p1, Lx1/a;->i:I

    :goto_2
    invoke-virtual {v4, p1}, Lp1/p;->a(Lx1/a;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, p1}, Lp1/p;->a(Lx1/a;)Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v2, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_7

    goto :goto_1

    :cond_7
    new-instance p1, Lp1/g;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Expected a name but was "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lx1/a;->B()I

    move-result v2

    invoke-static {v2}, Lt/a;->g(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lx1/a;->q()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_9
    invoke-virtual {p1}, Lx1/a;->l()V

    :goto_3
    move-object p1, v2

    :goto_4
    return-object p1
.end method

.method public final b(Lx1/b;Ljava/lang/Object;)V
    .locals 3

    check-cast p2, Ljava/util/Map;

    if-nez p2, :cond_0

    invoke-virtual {p1}, Lx1/b;->o()Lx1/b;

    goto :goto_1

    :cond_0
    iget-object v0, p0, Ls1/e;->d:Ls1/c;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Ls1/e;->b:Ls1/n;

    invoke-virtual {p1}, Lx1/b;->f()V

    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lx1/b;->m(Ljava/lang/String;)V

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Ls1/n;->b(Lx1/b;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Lx1/b;->l()V

    :goto_1
    return-void
.end method
