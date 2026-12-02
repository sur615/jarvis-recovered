.class public final Lb/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb/c;


# instance fields
.field public final b:LQ1/H;

.field public final synthetic c:Lb/z;


# direct methods
.method public constructor <init>(Lb/z;LQ1/H;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "onBackPressedCallback"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p1, p0, Lb/x;->c:Lb/z;

    iput-object p2, p0, Lb/x;->b:LQ1/H;

    return-void
.end method


# virtual methods
.method public final cancel()V
    .locals 4

    iget-object v0, p0, Lb/x;->c:Lb/z;

    iget-object v1, v0, Lb/z;->b:LY1/g;

    iget-object v2, p0, Lb/x;->b:LQ1/H;

    invoke-virtual {v1, v2}, LY1/g;->remove(Ljava/lang/Object;)Z

    iget-object v1, v0, Lb/z;->c:LQ1/H;

    invoke-static {v1, v2}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v3, v0, Lb/z;->c:LQ1/H;

    :cond_0
    iget-object v0, v2, LQ1/H;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v0, v2, LQ1/H;->c:Lkotlin/jvm/internal/h;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lk2/a;->invoke()Ljava/lang/Object;

    :cond_1
    iput-object v3, v2, LQ1/H;->c:Lkotlin/jvm/internal/h;

    return-void
.end method
