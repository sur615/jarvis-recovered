.class public final Ld0/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ld0/U;

.field public final synthetic d:Ld0/h;


# direct methods
.method public synthetic constructor <init>(Ld0/h;Ld0/U;I)V
    .locals 0

    iput p3, p0, Ld0/T;->b:I

    iput-object p1, p0, Ld0/T;->d:Ld0/h;

    iput-object p2, p0, Ld0/T;->c:Ld0/U;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Ld0/T;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ld0/T;->d:Ld0/h;

    iget-object v1, v0, Ld0/h;->b:Ljava/util/ArrayList;

    iget-object v2, p0, Ld0/T;->c:Ld0/U;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v0, v0, Ld0/h;->c:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-void

    :pswitch_0
    iget-object v0, p0, Ld0/T;->d:Ld0/h;

    iget-object v0, v0, Ld0/h;->b:Ljava/util/ArrayList;

    iget-object v1, p0, Ld0/T;->c:Ld0/U;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, v1, Ld0/U;->a:I

    iget-object v1, v1, Ld0/U;->c:Ld0/t;

    iget-object v1, v1, Ld0/t;->F:Landroid/view/View;

    invoke-static {v1, v0}, LC1/a;->a(Landroid/view/View;I)V

    :cond_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
