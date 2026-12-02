.class public final synthetic Ld/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/t;


# instance fields
.field public final synthetic b:Lb/m;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ld/b;

.field public final synthetic e:LK2/d;


# direct methods
.method public synthetic constructor <init>(Lb/m;Ljava/lang/String;Ld/b;LK2/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld/d;->b:Lb/m;

    iput-object p2, p0, Ld/d;->c:Ljava/lang/String;

    iput-object p3, p0, Ld/d;->d:Ld/b;

    iput-object p4, p0, Ld/d;->e:LK2/d;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/v;Landroidx/lifecycle/n;)V
    .locals 5

    iget-object p1, p0, Ld/d;->b:Lb/m;

    const-string v0, "this$0"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Ld/d;->c:Ljava/lang/String;

    const-string v1, "$key"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, p0, Ld/d;->d:Ld/b;

    iget-object v2, p0, Ld/d;->e:LK2/d;

    sget-object v3, Landroidx/lifecycle/n;->ON_START:Landroidx/lifecycle/n;

    iget-object v4, p1, Lb/m;->e:Ljava/util/LinkedHashMap;

    if-ne v3, p2, :cond_1

    new-instance p2, Ld/e;

    invoke-direct {p2, v2, v1}, Ld/e;-><init>(LK2/d;Ld/b;)V

    invoke-interface {v4, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p2, p1, Lb/m;->f:Ljava/util/LinkedHashMap;

    invoke-interface {p2, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {p2, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-interface {p2, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v1, v3}, Ld/b;->a(Ljava/lang/Object;)V

    :cond_0
    iget-object p1, p1, Lb/m;->g:Landroid/os/Bundle;

    invoke-static {p1, v0}, La/a;->x(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ld/a;

    if-eqz p2, :cond_3

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    iget p1, p2, Ld/a;->b:I

    iget-object p2, p2, Ld/a;->c:Landroid/content/Intent;

    invoke-virtual {v2, p1, p2}, LK2/d;->g0(ILandroid/content/Intent;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v1, p1}, Ld/b;->a(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    sget-object v1, Landroidx/lifecycle/n;->ON_STOP:Landroidx/lifecycle/n;

    if-ne v1, p2, :cond_2

    invoke-interface {v4, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    sget-object v1, Landroidx/lifecycle/n;->ON_DESTROY:Landroidx/lifecycle/n;

    if-ne v1, p2, :cond_3

    invoke-virtual {p1, v0}, Lb/m;->f(Ljava/lang/String;)V

    :cond_3
    :goto_0
    return-void
.end method
