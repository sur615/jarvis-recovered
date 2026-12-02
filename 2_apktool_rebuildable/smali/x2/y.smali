.class public abstract Lx2/y;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lx2/x;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lx2/x;->b:Lx2/x;

    const/4 v1, 0x3

    invoke-static {v1, v0}, Lkotlin/jvm/internal/w;->a(ILjava/lang/Object;)V

    sput-object v0, Lx2/y;->a:Lx2/x;

    return-void
.end method
