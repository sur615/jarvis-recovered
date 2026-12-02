.class public final Ld0/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/f0;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Ld0/K;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Landroidx/lifecycle/d0;
    .locals 1

    iget p1, p0, Ld0/K;->a:I

    packed-switch p1, :pswitch_data_0

    new-instance p1, Li0/a;

    invoke-direct {p1}, Li0/a;-><init>()V

    return-object p1

    :pswitch_0
    new-instance p1, Ld0/L;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Ld0/L;-><init>(Z)V

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
