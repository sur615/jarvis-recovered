.class public abstract Ly0/s;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ll0/d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Ll0/d;

    sget-object v1, Ly0/t;->a:Ly0/u;

    invoke-interface {v1}, Ly0/u;->getWebkitToCompatConverter()Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;

    move-result-object v1

    const/16 v2, 0x10

    invoke-direct {v0, v2, v1}, Ll0/d;-><init>(ILjava/lang/Object;)V

    sput-object v0, Ly0/s;->a:Ll0/d;

    return-void
.end method
