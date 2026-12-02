.class public final LC2/d;
.super Lkotlin/jvm/internal/j;
.source "SourceFile"

# interfaces
.implements Lk2/a;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:LC2/e;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LC2/e;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p4, p0, LC2/d;->b:I

    iput-object p1, p0, LC2/d;->c:LC2/e;

    iput-object p2, p0, LC2/d;->d:Ljava/lang/Object;

    iput-object p3, p0, LC2/d;->e:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LC2/d;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC2/d;->c:LC2/e;

    iget-object v0, v0, LC2/e;->b:LS2/a;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v1, p0, LC2/d;->d:Ljava/lang/Object;

    check-cast v1, LC2/l;

    invoke-virtual {v1}, LC2/l;->a()Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, LC2/d;->e:Ljava/lang/Object;

    check-cast v2, LC2/a;

    iget-object v2, v2, LC2/a;->h:LC2/p;

    iget-object v2, v2, LC2/p;->d:Ljava/lang/String;

    invoke-virtual {v0, v2, v1}, LS2/a;->k(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LC2/d;->c:LC2/e;

    iget-object v0, v0, LC2/e;->b:LS2/a;

    iget-object v1, p0, LC2/d;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    if-eqz v0, :cond_0

    iget-object v2, p0, LC2/d;->e:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v0, v2, v1}, LS2/a;->k(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-static {v1}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/security/cert/Certificate;

    const-string v3, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v2, Ljava/security/cert/X509Certificate;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
