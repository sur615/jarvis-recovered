.class public final Lt0/n;
.super Lt0/m;
.source "SourceFile"


# instance fields
.field public final synthetic a:Ls/b;

.field public final synthetic b:Lt0/o;


# direct methods
.method public constructor <init>(Lt0/o;Ls/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lt0/n;->b:Lt0/o;

    iput-object p2, p0, Lt0/n;->a:Ls/b;

    return-void
.end method


# virtual methods
.method public final a(Lt0/l;)V
    .locals 3

    iget-object v0, p0, Lt0/n;->b:Lt0/o;

    iget-object v0, v0, Lt0/o;->c:Landroid/widget/FrameLayout;

    iget-object v1, p0, Lt0/n;->a:Ls/b;

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, Ls/k;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {p1, p0}, Lt0/l;->x(Lt0/j;)Lt0/l;

    return-void
.end method
