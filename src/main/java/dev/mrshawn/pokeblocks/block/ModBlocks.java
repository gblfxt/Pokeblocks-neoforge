package dev.mrshawn.pokeblocks.block;

import dev.mrshawn.pokeblocks.Pokeblocks;
import dev.mrshawn.pokeblocks.block.custom.PokedollBlock;
import dev.mrshawn.pokeblocks.block.custom.SittablePokedollBlock;
import dev.mrshawn.pokeblocks.block.custom.WashingMachinePokedollBlock;
import dev.mrshawn.pokeblocks.block.entity.SkibidiMewlet.PokedollGiganticSkibidiMewletBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.SkibidiMewlet.PokedollSkibidiMewletBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.absol.PokedollAbsolBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.absol.PokedollGiganticAbsolBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.absol.PokedollGiganticShinyAbsolBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.absol.PokedollShinyAbsolBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ampharos.PokedollAmpharosBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ampharos.PokedollGiganticAmpharosBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ampharos.PokedollGiganticShinyAmpharosBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ampharos.PokedollShinyAmpharosBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.applin_basket.PokedollApplinBasketBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.applin_basket.PokedollShinyApplinBasketBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.arboliva.PokedollArbolivaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.arboliva.PokedollGiganticArbolivaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.arboliva.PokedollGiganticShinyArbolivaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.arboliva.PokedollShinyArbolivaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.beartic.PokedollBearticBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.beartic.PokedollGiganticBearticBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.beartic.PokedollGiganticShinyBearticBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.beartic.PokedollShinyBearticBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bellossom.PokedollBellossomBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bellossom.PokedollGiganticBellossomBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bellossom.PokedollGiganticShinyBellossomBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bellossom.PokedollShinyBellossomBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.blastoise.PokedollBlastoiseBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.blastoise.PokedollGiganticBlastoiseBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.blastoise.PokedollGiganticShinyBlastoiseBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.blastoise.PokedollShinyBlastoiseBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.PokedollBulbasaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.PokedollGiganticBulbasaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.PokedollGiganticShinyBulbasaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.PokedollShinyBulbasaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.worldPositioned.PokedollBulbasaurPosedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.worldPositioned.PokedollGiganticBulbasaurPosedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.worldPositioned.PokedollGiganticShinyBulbasaurPosedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.worldPositioned.PokedollShinyBulbasaurPosedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.PokedollCalyrexBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.PokedollGiganticCalyrexBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.PokedollGiganticShinyCalyrexBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.PokedollShinyCalyrexBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.animated.PokedollCalyrexAnimatedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.animated.PokedollGiganticCalyrexAnimatedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.animated.PokedollGiganticShinyCalyrexAnimatedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.animated.PokedollShinyCalyrexAnimatedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cetoddle.PokedollCetoddleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cetoddle.PokedollGiganticCetoddleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cetoddle.PokedollGiganticShinyCetoddleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cetoddle.PokedollShinyCetoddleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.charmander.PokedollCharmanderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.charmander.PokedollGiganticCharmanderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.charmander.PokedollGiganticShinyCharmanderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.charmander.PokedollShinyCharmanderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cloyster.PokedollCloysterBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cloyster.PokedollGiganticCloysterBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cloyster.PokedollGiganticShinyCloysterBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cloyster.PokedollShinyCloysterBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corviknight.PokedollCorviknightBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corviknight.PokedollGiganticCorviknightBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corviknight.PokedollGiganticShinyCorviknightBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corviknight.PokedollShinyCorviknightBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corvisquire.PokedollCorvisquireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corvisquire.PokedollGiganticCorvisquireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corvisquire.PokedollGiganticShinyCorvisquireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corvisquire.PokedollShinyCorvisquireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cubchoo.*;
import dev.mrshawn.pokeblocks.block.entity.delibird.PokedollDelibirdBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.delibird.PokedollGiganticDelibirdBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.delibird.PokedollGiganticShinyDelibirdBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.delibird.PokedollShinyDelibirdBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.dolliv.PokedollDollivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.dolliv.PokedollGiganticDollivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.dolliv.PokedollGiganticShinyDollivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.dolliv.PokedollShinyDollivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.drifloon.PokedollDrifloonBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.drifloon.PokedollGiganticDrifloonBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.drifloon.PokedollGiganticShinyDrifloonBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.drifloon.PokedollShinyDrifloonBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eevee.PokedollEeveeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eevee.PokedollGiganticEeveeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eevee.PokedollGiganticShinyEeveeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eevee.PokedollShinyEeveeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eiscue.PokedollEiscueBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eiscue.PokedollGiganticEiscueBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eiscue.PokedollGiganticShinyEiscueBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eiscue.PokedollShinyEiscueBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.figurines.*;
import dev.mrshawn.pokeblocks.block.entity.flaaffy.PokedollFlaaffyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.flaaffy.PokedollGiganticFlaaffyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.flaaffy.PokedollGiganticShinyFlaaffyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.flaaffy.PokedollShinyFlaaffyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.frigibax.PokedollFrigibaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.frigibax.PokedollGiganticFrigibaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.frigibax.PokedollGiganticShinyFrigibaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.frigibax.PokedollShinyFrigibaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.froslass.PokedollFroslassBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.froslass.PokedollGiganticFroslassBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.froslass.PokedollGiganticShinyFroslassBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.froslass.PokedollShinyFroslassBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.furret.PokedollFurretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.furret.PokedollGiganticFurretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.furret.PokedollGiganticShinyFurretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.furret.PokedollShinyFurretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gastly.PokedollGastlyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gastly.PokedollGiganticGastlyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gastly.PokedollGiganticShinyGastlyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gastly.PokedollShinyGastlyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gengar.PokedollGengarBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gengar.PokedollGiganticGengarBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gengar.PokedollGiganticShinyGengarBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gengar.PokedollShinyGengarBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gholdengo.*;
import dev.mrshawn.pokeblocks.block.entity.glalie.PokedollGiganticGlalieBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.glalie.PokedollGiganticShinyGlalieBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.glalie.PokedollGlalieBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.glalie.PokedollShinyGlalieBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.happiny.PokedollGiganticHappinyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.happiny.PokedollGiganticShinyHappinyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.happiny.PokedollHappinyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.happiny.PokedollShinyHappinyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.headpile.EiscueHeadpileBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.headpile.EiscueShinyHeadpileBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.headpile.PokedollGiganticHeadpileBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.headpile.PokedollGiganticShinyHeadpileBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ivysaur.PokedollGiganticIvysaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ivysaur.PokedollGiganticShinyIvysaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ivysaur.PokedollIvysaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ivysaur.PokedollShinyIvysaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.kyogre.PokedollGiganticKyogreBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.kyogre.PokedollGiganticShinyKyogreBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.kyogre.PokedollKyogreBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.kyogre.PokedollShinyKyogreBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.lickitung.PokedollGiganticLickitungBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.lickitung.PokedollGiganticShinyLickitungBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.lickitung.PokedollLickitungBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.lickitung.PokedollShinyLickitungBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.luvdisc.*;
import dev.mrshawn.pokeblocks.block.entity.magikarp_fishbowl.PokedollMagikarpFishbowlBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.magikarp_fishbowl.PokedollShinyMagikarpFishbowlBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.mareep.PokedollGiganticMareepBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.mareep.PokedollGiganticShinyMareepBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.mareep.PokedollMareepBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.mareep.PokedollShinyMareepBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.marshadow.*;
import dev.mrshawn.pokeblocks.block.entity.mimikyu.PokedollGiganticMimikyuBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.mimikyu.PokedollGiganticShinyMimikyuBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.mimikyu.PokedollMimikyuBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.mimikyu.PokedollShinyMimikyuBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.munchlax.PokedollGiganticMunchlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.munchlax.PokedollGiganticShinyMunchlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.munchlax.PokedollMunchlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.munchlax.PokedollShinyMunchlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.noice.PokedollGiganticNoiceBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.noice.PokedollGiganticShinyNoiceBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.noice.PokedollNoiceBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.noice.PokedollShinyNoiceBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.palossand.PokedollGiganticPalossandBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.palossand.PokedollGiganticShinyPalossandBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.palossand.PokedollPalossandBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.palossand.PokedollShinyPalossandBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.phantump.PokedollGiganticPhantumpBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.phantump.PokedollGiganticShinyPhantumpBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.phantump.PokedollPhantumpBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.phantump.PokedollShinyPhantumpBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.piloswine.PokedollGiganticPiloswineBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.piloswine.PokedollGiganticShinyPiloswineBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.piloswine.PokedollPiloswineBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.piloswine.PokedollShinyPiloswineBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.pokemon_trophy.PokedollPokemonTrophyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.pumpkaboo.PokedollGiganticPumpkabooBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.pumpkaboo.PokedollGiganticShinyPumpkabooBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.pumpkaboo.PokedollPumpkabooBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.pumpkaboo.PokedollShinyPumpkabooBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.quagsire.PokedollGiganticQuagsireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.quagsire.PokedollGiganticShinyQuagsireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.quagsire.PokedollQuagsireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.quagsire.PokedollShinyQuagsireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rabsca.PokedollGiganticRabscaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rabsca.PokedollGiganticShinyRabscaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rabsca.PokedollRabscaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rabsca.PokedollShinyRabscaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rellor.PokedollGiganticRellorBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rellor.PokedollGiganticShinyRellorBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rellor.PokedollRellorBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rellor.PokedollShinyRellorBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.riolu.PokedollGiganticRioluBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.riolu.PokedollGiganticShinyRioluBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.riolu.PokedollRioluBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.riolu.PokedollShinyRioluBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rookidee.PokedollGiganticRookideeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rookidee.PokedollGiganticShinyRookideeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rookidee.PokedollRookideeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rookidee.PokedollShinyRookideeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rowlet.PokedollGiganticRowletBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rowlet.PokedollGiganticShinyRowletBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rowlet.PokedollRowletBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rowlet.PokedollShinyRowletBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sableye.PokedollGiganticSableyeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sableye.PokedollGiganticShinySableyeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sableye.PokedollSableyeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sableye.PokedollShinySableyeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sandygast.PokedollGiganticSandygastBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sandygast.PokedollGiganticShinySandygastBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sandygast.PokedollSandygastBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sandygast.PokedollShinySandygastBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sentret.PokedollGiganticSentretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sentret.PokedollGiganticShinySentretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sentret.PokedollSentretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sentret.PokedollShinySentretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.shellder.PokedollGiganticShellderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.shellder.PokedollGiganticShinyShellderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.shellder.PokedollShellderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.shellder.PokedollShinyShellderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.smoliv.PokedollGiganticShinySmolivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.smoliv.PokedollGiganticSmolivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.smoliv.PokedollShinySmolivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.smoliv.PokedollSmolivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorlax.PokedollGiganticShinySnorlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorlax.PokedollGiganticSnorlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorlax.PokedollShinySnorlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorlax.PokedollSnorlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.PokedollGiganticShinySnoruntBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.PokedollGiganticSnoruntBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.PokedollShinySnoruntBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.PokedollSnoruntBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.snorunt_family.PokedollGiganticShinySnoruntFamilyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.snorunt_family.PokedollGiganticSnoruntFamilyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.snorunt_family.PokedollShinySnoruntFamilyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.snorunt_family.PokedollSnoruntFamilyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.spheal.PokedollGiganticShinySphealBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.spheal.PokedollGiganticSphealBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.spheal.PokedollShinySphealBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.spheal.PokedollSphealBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.squirtle.PokedollGiganticShinySquirtleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.squirtle.PokedollGiganticSquirtleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.squirtle.PokedollShinySquirtleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.squirtle.PokedollSquirtleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.stonjourner.PokedollGiganticShinyStonjournerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.stonjourner.PokedollGiganticStonjournerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.stonjourner.PokedollShinyStonjournerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.stonjourner.PokedollStonjournerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.swinub.PokedollGiganticShinySwinubBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.swinub.PokedollGiganticSwinubBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.swinub.PokedollShinySwinubBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.swinub.PokedollSwinubBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.treecko.PokedollGiganticShinyTreeckoBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.treecko.PokedollGiganticTreeckoBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.treecko.PokedollShinyTreeckoBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.treecko.PokedollTreeckoBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.trevenant.PokedollGiganticShinyTrevenantBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.trevenant.PokedollGiganticTrevenantBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.trevenant.PokedollShinyTrevenantBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.trevenant.PokedollTrevenantBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.tropius.PokedollGiganticShinyTropiusBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.tropius.PokedollGiganticTropiusBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.tropius.PokedollShinyTropiusBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.tropius.PokedollTropiusBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.venusaur.PokedollGiganticShinyVenusaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.venusaur.PokedollGiganticVenusaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.venusaur.PokedollShinyVenusaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.venusaur.PokedollVenusaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailmer.PokedollGiganticShinyWailmerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailmer.PokedollGiganticWailmerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailmer.PokedollShinyWailmerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailmer.PokedollWailmerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailord.PokedollGiganticShinyWailordBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailord.PokedollGiganticWailordBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailord.PokedollShinyWailordBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailord.PokedollWailordBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wartortle.PokedollGiganticShinyWartortleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wartortle.PokedollGiganticWartortleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wartortle.PokedollShinyWartortleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wartortle.PokedollWartortleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.washing_machine.PokedollGiganticWashingMachineBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.washing_machine.PokedollWashingMachineBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wooper.PokedollGiganticShinyWooperBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wooper.PokedollGiganticWooperBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wooper.PokedollShinyWooperBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wooper.PokedollWooperBlockEntity;
import dev.mrshawn.pokeblocks.constants.PokeIDs;
import dev.mrshawn.pokeblocks.constants.Shapes;
import dev.mrshawn.pokeblocks.item.ModItems;
import dev.mrshawn.pokeblocks.utils.ServerHandler;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.InteractionResult;
import net.minecraft.ChatFormatting;
import net.minecraft.world.InteractionHand;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;

public class ModBlocks {

	public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, Pokeblocks.MOD_ID);

	public static final DeferredHolder<Block, Block> POKEDOLL_CALYREX = BLOCKS.register(PokeIDs.POKEDOLL_CALYREX,
			() -> new PokedollBlock<>(() -> PokedollCalyrexBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_CALYREX = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_CALYREX,
			() -> new PokedollBlock<>(() -> PokedollShinyCalyrexBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_CALYREX_ANIMATED = BLOCKS.register(PokeIDs.POKEDOLL_CALYREX_ANIMATED,
			() -> new PokedollBlock<>(() -> PokedollCalyrexAnimatedBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_CALYREX_ANIMATED = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_CALYREX_ANIMATED,
			() -> new PokedollBlock<>(() -> PokedollShinyCalyrexAnimatedBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_BULBASAUR = BLOCKS.register(PokeIDs.POKEDOLL_BULBASAUR,
			() -> new PokedollBlock<>(() -> PokedollBulbasaurBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_BULBASAUR = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_BULBASAUR,
			() -> new PokedollBlock<>(() -> PokedollShinyBulbasaurBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_BULBASAUR_POSED = BLOCKS.register(PokeIDs.POKEDOLL_BULBASAUR_POSED,
			() -> new PokedollBlock<>(() -> PokedollBulbasaurPosedBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_BULBASAUR_POSED = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_BULBASAUR_POSED,
			() -> new PokedollBlock<>(() -> PokedollShinyBulbasaurPosedBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SQUIRTLE = BLOCKS.register(PokeIDs.POKEDOLL_SQUIRTLE,
			() -> new PokedollBlock<>(() -> PokedollSquirtleBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_SQUIRTLE = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_SQUIRTLE,
			() -> new PokedollBlock<>(() -> PokedollShinySquirtleBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_CHARMANDER = BLOCKS.register(PokeIDs.POKEDOLL_CHARMANDER,
			() -> new PokedollBlock<>(() -> PokedollCharmanderBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_CHARMANDER = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_CHARMANDER,
			() -> new PokedollBlock<>(() -> PokedollShinyCharmanderBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_LICKITUNG = BLOCKS.register(PokeIDs.POKEDOLL_LICKITUNG,
			() -> new PokedollBlock<>(() -> PokedollLickitungBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_LICKITUNG = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_LICKITUNG,
			() -> new PokedollBlock<>(() -> PokedollShinyLickitungBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_MAREEP = BLOCKS.register(PokeIDs.POKEDOLL_MAREEP,
			() -> new PokedollBlock<>(() -> PokedollMareepBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_MAREEP = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_MAREEP,
			() -> new PokedollBlock<>(() -> PokedollShinyMareepBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_FLAAFFY = BLOCKS.register(PokeIDs.POKEDOLL_FLAAFFY,
			() -> new PokedollBlock<>(() -> PokedollFlaaffyBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_FLAAFFY = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_FLAAFFY,
			() -> new PokedollBlock<>(() -> PokedollShinyFlaaffyBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SMOLIV = BLOCKS.register(PokeIDs.POKEDOLL_SMOLIV,
			() -> new PokedollBlock<>(() -> PokedollSmolivBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_SMOLIV = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_SMOLIV,
			() -> new PokedollBlock<>(() -> PokedollShinySmolivBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_DOLLIV = BLOCKS.register(PokeIDs.POKEDOLL_DOLLIV,
			() -> new PokedollBlock<>(() -> PokedollDollivBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_DOLLIV = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_DOLLIV,
			() -> new PokedollBlock<>(() -> PokedollShinyDollivBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_ARBOLIVA = BLOCKS.register(PokeIDs.POKEDOLL_ARBOLIVA,
			() -> new PokedollBlock<>(() -> PokedollArbolivaBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_ARBOLIVA = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_ARBOLIVA,
			() -> new PokedollBlock<>(() -> PokedollShinyArbolivaBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_WASHING_MACHINE = BLOCKS.register(PokeIDs.POKEDOLL_WASHING_MACHINE,
			() -> new WashingMachinePokedollBlock<>(() -> PokedollWashingMachineBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SNORLAX = BLOCKS.register(PokeIDs.POKEDOLL_SNORLAX,
			() -> new PokedollBlock<>(() -> PokedollSnorlaxBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_SNORLAX = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_SNORLAX,
			() -> new PokedollBlock<>(() -> PokedollShinySnorlaxBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_AMPHAROS = BLOCKS.register(PokeIDs.POKEDOLL_AMPHAROS,
			() -> new PokedollBlock<>(() -> PokedollAmpharosBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_AMPHAROS = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_AMPHAROS,
			() -> new PokedollBlock<>(() -> PokedollShinyAmpharosBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SENTRET = BLOCKS.register(PokeIDs.POKEDOLL_SENTRET,
			() -> new PokedollBlock<>(() -> PokedollSentretBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_SENTRET = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_SENTRET,
			() -> new PokedollBlock<>(() -> PokedollShinySentretBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_FURRET = BLOCKS.register(PokeIDs.POKEDOLL_FURRET,
			() -> new PokedollBlock<>(() -> PokedollFurretBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_FURRET = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_FURRET,
			() -> new PokedollBlock<>(() -> PokedollShinyFurretBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_APPLIN_BASKET = BLOCKS.register(PokeIDs.APPLIN_BASKET,
			() -> new PokedollBlock<>(Blocks.OAK_PLANKS, () -> PokedollApplinBasketBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_APPLIN_BASKET = BLOCKS.register(PokeIDs.SHINY_APPLIN_BASKET,
			() -> new PokedollBlock<>(Blocks.OAK_PLANKS, () -> PokedollShinyApplinBasketBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_MUNCHLAX = BLOCKS.register(PokeIDs.POKEDOLL_MUNCHLAX,
			() -> new PokedollBlock<>(() -> PokedollMunchlaxBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_MUNCHLAX = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_MUNCHLAX,
			() -> new PokedollBlock<>(() -> PokedollShinyMunchlaxBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_RABSCA = BLOCKS.register(PokeIDs.POKEDOLL_RABSCA,
			() -> new PokedollBlock<>(() -> PokedollRabscaBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_RABSCA = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_RABSCA,
			() -> new PokedollBlock<>(() -> PokedollShinyRabscaBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_RELLOR = BLOCKS.register(PokeIDs.POKEDOLL_RELLOR,
			() -> new PokedollBlock<>(() -> PokedollRellorBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_RELLOR = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_RELLOR,
			() -> new PokedollBlock<>(() -> PokedollShinyRellorBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_WARTORTLE = BLOCKS.register(PokeIDs.POKEDOLL_WARTORTLE,
			() -> new PokedollBlock<>(() -> PokedollWartortleBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_WARTORTLE = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_WARTORTLE,
			() -> new PokedollBlock<>(() -> PokedollShinyWartortleBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SABLEYE = BLOCKS.register(PokeIDs.POKEDOLL_SABLEYE,
			() -> new PokedollBlock<>(() -> PokedollSableyeBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_SABLEYE = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_SABLEYE,
			() -> new PokedollBlock<>(() -> PokedollShinySableyeBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_ABSOL = BLOCKS.register(PokeIDs.POKEDOLL_ABSOL,
			() -> new PokedollBlock<>(() -> PokedollAbsolBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_ABSOL = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_ABSOL,
			() -> new PokedollBlock<>(() -> PokedollShinyAbsolBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_HAPPINY = BLOCKS.register(PokeIDs.POKEDOLL_HAPPINY,
			() -> new PokedollBlock<>(() -> PokedollHappinyBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_HAPPINY = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_HAPPINY,
			() -> new PokedollBlock<>(() -> PokedollShinyHappinyBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_IVYSAUR = BLOCKS.register(PokeIDs.POKEDOLL_IVYSAUR,
			() -> new PokedollBlock<>(() -> PokedollIvysaurBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_IVYSAUR = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_IVYSAUR,
			() -> new PokedollBlock<>(() -> PokedollShinyIvysaurBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_VENUSAUR = BLOCKS.register(PokeIDs.POKEDOLL_VENUSAUR,
			() -> new PokedollBlock<>(() -> PokedollVenusaurBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_VENUSAUR = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_VENUSAUR,
			() -> new PokedollBlock<>(() -> PokedollShinyVenusaurBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_MAGIKARP_FISHBOWL = BLOCKS.register(PokeIDs.MAGIKARP_FISHBOWL,
			() -> new PokedollBlock<>(Blocks.GLASS, () -> PokedollMagikarpFishbowlBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_MAGIKARP_FISHBOWL = BLOCKS.register(PokeIDs.SHINY_MAGIKARP_FISHBOWL,
			() -> new PokedollBlock<>(Blocks.GLASS, () -> PokedollShinyMagikarpFishbowlBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_POKEMON_TROPHY = BLOCKS.register(PokeIDs.POKEMON_TROPHY,
			() -> new PokedollBlock<>(Shapes.TROPHY_SHAPE, () -> PokedollPokemonTrophyBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_BLASTOISE = BLOCKS.register(PokeIDs.POKEDOLL_BLASTOISE,
			() -> new PokedollBlock<>(() -> PokedollBlastoiseBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_BLASTOISE = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_BLASTOISE,
			() -> new PokedollBlock<>(() -> PokedollShinyBlastoiseBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SWINUB = BLOCKS.register(PokeIDs.POKEDOLL_SWINUB,
			() -> new PokedollBlock<>(() -> PokedollSwinubBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_SWINUB = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_SWINUB,
			() -> new PokedollBlock<>(() -> PokedollShinySwinubBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_AIRUHSEA_FIGURINE = BLOCKS.register(PokeIDs.AIRUHSEA_FIGURINE,
			() -> new PokedollBlock<>(Shapes.FIGURINE_SHAPE, () -> PokedollAiruhseaFigurineBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_DAMORGO_FIGURINE = BLOCKS.register(PokeIDs.DAMORGO_FIGURINE,
			() -> new PokedollBlock<>(Shapes.FIGURINE_SHAPE, () -> PokedollDamorgoFigurineBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_DONCHEADLE_FIGURINE = BLOCKS.register(PokeIDs.DONCHEADLE_FIGURINE,
			() -> new PokedollBlock<>(Shapes.FIGURINE_SHAPE, () -> PokedollDoncheadleFigurineBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_WOOPER = BLOCKS.register(PokeIDs.POKEDOLL_WOOPER,
			() -> new PokedollBlock<>(() -> PokedollWooperBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_WOOPER = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_WOOPER,
			() -> new PokedollBlock<>(() -> PokedollShinyWooperBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_QUAGSIRE = BLOCKS.register(PokeIDs.POKEDOLL_QUAGSIRE,
			() -> new PokedollBlock<>(() -> PokedollQuagsireBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_QUAGSIRE = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_QUAGSIRE,
			() -> new PokedollBlock<>(() -> PokedollShinyQuagsireBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_GASTLY = BLOCKS.register(PokeIDs.POKEDOLL_GASTLY,
			() -> new PokedollBlock<>(() -> PokedollGastlyBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_GASTLY = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_GASTLY,
			() -> new PokedollBlock<>(() -> PokedollShinyGastlyBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_GENGAR = BLOCKS.register(PokeIDs.POKEDOLL_GENGAR,
			() -> new PokedollBlock<>(() -> PokedollGengarBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_GENGAR = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_GENGAR,
			() -> new PokedollBlock<>(() -> PokedollShinyGengarBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_DRIFLOON = BLOCKS.register(PokeIDs.POKEDOLL_DRIFLOON,
			() -> new PokedollBlock<>(() -> PokedollDrifloonBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_DRIFLOON = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_DRIFLOON,
			() -> new PokedollBlock<>(() -> PokedollShinyDrifloonBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_ROOKIDEE = BLOCKS.register(PokeIDs.POKEDOLL_ROOKIDEE,
			() -> new PokedollBlock<>(() -> PokedollRookideeBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_ROOKIDEE = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_ROOKIDEE,
			() -> new PokedollBlock<>(() -> PokedollShinyRookideeBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_CORVISQUIRE = BLOCKS.register(PokeIDs.POKEDOLL_CORVISQUIRE,
			() -> new PokedollBlock<>(() -> PokedollCorvisquireBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_CORVISQUIRE = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_CORVISQUIRE,
			() -> new PokedollBlock<>(() -> PokedollShinyCorvisquireBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_CORVIKNIGHT = BLOCKS.register(PokeIDs.POKEDOLL_CORVIKNIGHT,
			() -> new PokedollBlock<>(() -> PokedollCorviknightBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_CORVIKNIGHT = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_CORVIKNIGHT,
			() -> new PokedollBlock<>(() -> PokedollShinyCorviknightBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_STONJOURNER = BLOCKS.register(PokeIDs.POKEDOLL_STONJOURNER,
			() -> new PokedollBlock<>(() -> PokedollStonjournerBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_STONJOURNER = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_STONJOURNER,
			() -> new PokedollBlock<>(() -> PokedollShinyStonjournerBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_EEVEE = BLOCKS.register(PokeIDs.POKEDOLL_EEVEE,
			() -> new PokedollBlock<>(() -> PokedollEeveeBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_EEVEE = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_EEVEE,
			() -> new PokedollBlock<>(() -> PokedollShinyEeveeBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_SANDYGAST = BLOCKS.register(PokeIDs.POKEDOLL_SANDYGAST,
			() -> new PokedollBlock<>(() -> PokedollSandygastBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_SANDYGAST = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_SANDYGAST,
			() -> new PokedollBlock<>(() -> PokedollShinySandygastBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_PALOSSAND = BLOCKS.register(PokeIDs.POKEDOLL_PALOSSAND,
			() -> new PokedollBlock<>(() -> PokedollPalossandBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_PALOSSAND = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_PALOSSAND,
			() -> new PokedollBlock<>(() -> PokedollShinyPalossandBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_GHOLDENGO = BLOCKS.register(PokeIDs.POKEDOLL_GHOLDENGO,
			() -> new PokedollBlock<>(() -> PokedollGholdengoBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_GHOLDENGO = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_GHOLDENGO,
			() -> new PokedollBlock<>(() -> PokedollShinyGholdengoBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_NETHERITE_GHOLDENGO = BLOCKS.register(PokeIDs.POKEDOLL_NETHERITE_GHOLDENGO,
			() -> new PokedollBlock<>(() -> PokedollNetheriteGholdengoBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_NETHERITE_GHOLDENGO = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_NETHERITE_GHOLDENGO,
			() -> new PokedollBlock<>(() -> PokedollShinyNetheriteGholdengoBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_SHELLDER = BLOCKS.register(PokeIDs.POKEDOLL_SHELLDER,
			() -> new PokedollBlock<>(() -> PokedollShellderBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_SHELLDER = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_SHELLDER,
			() -> new PokedollBlock<>(() -> PokedollShinyShellderBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_CLOYSTER = BLOCKS.register(PokeIDs.POKEDOLL_CLOYSTER,
			() -> new PokedollBlock<>(() -> PokedollCloysterBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_CLOYSTER = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_CLOYSTER,
			() -> new PokedollBlock<>(() -> PokedollShinyCloysterBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_WAILMER = BLOCKS.register(PokeIDs.POKEDOLL_WAILMER,
			() -> new PokedollBlock<>(() -> PokedollWailmerBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_WAILMER = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_WAILMER,
			() -> new PokedollBlock<>(() -> PokedollShinyWailmerBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_WAILORD = BLOCKS.register(PokeIDs.POKEDOLL_WAILORD,
			() -> new PokedollBlock<>(() -> PokedollWailordBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_WAILORD = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_WAILORD,
			() -> new PokedollBlock<>(() -> PokedollShinyWailordBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_TROPIUS = BLOCKS.register(PokeIDs.POKEDOLL_TROPIUS,
			() -> new PokedollBlock<>(() -> PokedollTropiusBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_TROPIUS = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_TROPIUS,
			() -> new PokedollBlock<>(() -> PokedollShinyTropiusBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_KYOGRE = BLOCKS.register(PokeIDs.POKEDOLL_KYOGRE,
			() -> new PokedollBlock<>(() -> PokedollKyogreBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_KYOGRE = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_KYOGRE,
			() -> new PokedollBlock<>(() -> PokedollShinyKyogreBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_PHANTUMP = BLOCKS.register(PokeIDs.POKEDOLL_PHANTUMP,
			() -> new PokedollBlock<>(() -> PokedollPhantumpBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_PHANTUMP = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_PHANTUMP,
			() -> new PokedollBlock<>(() -> PokedollShinyPhantumpBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_PUMPKABOO = BLOCKS.register(PokeIDs.POKEDOLL_PUMPKABOO,
			() -> new PokedollBlock<>(() -> PokedollPumpkabooBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_PUMPKABOO = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_PUMPKABOO,
			() -> new PokedollBlock<>(() -> PokedollShinyPumpkabooBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_TREVENANT = BLOCKS.register(PokeIDs.POKEDOLL_TREVENANT,
			() -> new PokedollBlock<>(() -> PokedollTrevenantBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_TREVENANT = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_TREVENANT,
			() -> new PokedollBlock<>(() -> PokedollShinyTrevenantBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_MARSHADOW = BLOCKS.register(PokeIDs.POKEDOLL_MARSHADOW,
			() -> new PokedollBlock<>(() -> PokedollMarshadowBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_MARSHADOW = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_MARSHADOW,
			() -> new PokedollBlock<>(() -> PokedollShinyMarshadowBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_MARSHADOW_ZENITH = BLOCKS.register(PokeIDs.POKEDOLL_MARSHADOW_ZENITH,
			() -> new PokedollBlock<>(() -> PokedollMarshadowZenithBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_MARSHADOW_ZENITH = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_MARSHADOW_ZENITH,
			() -> new PokedollBlock<>(() -> PokedollShinyMarshadowZenithBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_BELLOSSOM = BLOCKS.register(PokeIDs.POKEDOLL_BELLOSSOM,
			() -> new PokedollBlock<>(() -> PokedollBellossomBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_BELLOSSOM = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_BELLOSSOM,
			() -> new PokedollBlock<>(() -> PokedollShinyBellossomBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_ROWLET = BLOCKS.register(PokeIDs.POKEDOLL_ROWLET,
			() -> new PokedollBlock<>(() -> PokedollRowletBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_ROWLET = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_ROWLET,
			() -> new PokedollBlock<>(() -> PokedollShinyRowletBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_MIMIKYU = BLOCKS.register(PokeIDs.POKEDOLL_MIMIKYU,
			() -> new PokedollBlock<>(() -> PokedollMimikyuBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_MIMIKYU = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_MIMIKYU,
			() -> new PokedollBlock<>(() -> PokedollShinyMimikyuBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_PILOSWINE = BLOCKS.register(PokeIDs.POKEDOLL_PILOSWINE,
			() -> new PokedollBlock<>(() -> PokedollPiloswineBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_PILOSWINE = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_PILOSWINE,
			() -> new PokedollBlock<>(() -> PokedollShinyPiloswineBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_CUBCHOO = BLOCKS.register(PokeIDs.POKEDOLL_CUBCHOO,
			() -> new PokedollBlock<>(() -> PokedollCubchooBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_CUBCHOO = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_CUBCHOO,
			() -> new PokedollBlock<>(() -> PokedollShinyCubchooBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_BEARTIC = BLOCKS.register(PokeIDs.POKEDOLL_BEARTIC,
			() -> new PokedollBlock<>(() -> PokedollBearticBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_BEARTIC = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_BEARTIC,
			() -> new PokedollBlock<>(() -> PokedollShinyBearticBlockEntity.class));

	public static final DeferredHolder<Block, Block> POKEDOLL_EISCUE = BLOCKS.register(PokeIDs.POKEDOLL_EISCUE,
			() -> new PokedollBlock<>(() -> PokedollEiscueBlockEntity.class));
	public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_EISCUE = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_EISCUE,
			() -> new PokedollBlock<>(() -> PokedollShinyEiscueBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_NOICE = BLOCKS.register(PokeIDs.POKEDOLL_EISCUE_NOICE,
			() -> new PokedollBlock<>(() -> PokedollNoiceBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_NOICE = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_EISCUE_NOICE,
			() -> new PokedollBlock<>(() -> PokedollShinyNoiceBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_CETODDLE = BLOCKS.register(PokeIDs.POKEDOLL_CETODDLE,
			() -> new PokedollBlock<>(() -> PokedollCetoddleBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_CETODDLE = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_CETODDLE,
			() -> new PokedollBlock<>(() -> PokedollShinyCetoddleBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_LUVDISC_CUSHION = BLOCKS.register(PokeIDs.LUVDISC_CUSHION,
			() -> new SittablePokedollBlock<>(() -> PokedollLuvdiscCushionBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_DELIBIRD = BLOCKS.register(PokeIDs.POKEDOLL_DELIBIRD,
			() -> new PokedollBlock<>(() -> PokedollDelibirdBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_DELIBIRD = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_DELIBIRD,
			() -> new PokedollBlock<>(() -> PokedollShinyDelibirdBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_TREECKO = BLOCKS.register(PokeIDs.POKEDOLL_TREECKO,
			() -> new PokedollBlock<>(() -> PokedollTreeckoBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_TREECKO = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_TREECKO,
			() -> new PokedollBlock<>(() -> PokedollShinyTreeckoBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_SNORUNT = BLOCKS.register(PokeIDs.POKEDOLL_SNORUNT,
			() -> new PokedollBlock<>(() -> PokedollSnoruntBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_SNORUNT = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_SNORUNT,
			() -> new PokedollBlock<>(() -> PokedollShinySnoruntBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_GLALIE = BLOCKS.register(PokeIDs.POKEDOLL_GLALIE,
			() -> new PokedollBlock<>(() -> PokedollGlalieBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_GLALIE = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_GLALIE,
			() -> new PokedollBlock<>(() -> PokedollShinyGlalieBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_SPHEAL = BLOCKS.register(PokeIDs.POKEDOLL_SPHEAL,
			() -> new PokedollBlock<>(() -> PokedollSphealBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_SPHEAL = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_SPHEAL,
			() -> new PokedollBlock<>(() -> PokedollShinySphealBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_LUVDISC = BLOCKS.register(PokeIDs.POKEDOLL_LUVDISC,
			() -> new PokedollBlock<>(() -> PokedollLuvdiscBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_LUVDISC = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_LUVDISC,
			() -> new PokedollBlock<>(() -> PokedollShinyLuvdiscBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_RIOLU = BLOCKS.register(PokeIDs.POKEDOLL_RIOLU,
			() -> new PokedollBlock<>(() -> PokedollRioluBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_RIOLU = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_RIOLU,
			() -> new PokedollBlock<>(() -> PokedollShinyRioluBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_FROSLASS = BLOCKS.register(PokeIDs.POKEDOLL_FROSLASS,
			() -> new PokedollBlock<>(() -> PokedollFroslassBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_FROSLASS = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_FROSLASS,
			() -> new PokedollBlock<>(() -> PokedollShinyFroslassBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_FRIGIBAX = BLOCKS.register(PokeIDs.POKEDOLL_FRIGIBAX,
			() -> new PokedollBlock<>(() -> PokedollFrigibaxBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_FRIGIBAX = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_FRIGIBAX,
			() -> new PokedollBlock<>(() -> PokedollShinyFrigibaxBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_ANIMATED_CUBCHOO = BLOCKS.register(PokeIDs.POKEDOLL_ANIMATED_CUBCHOO,
			() -> new PokedollBlock<>(() -> PokedollAnimatedCubchooBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_ANIMATED_CUBCHOO = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_ANIMATED_CUBCHOO,
			() -> new PokedollBlock<>(() -> PokedollShinyAnimatedCubchooBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_SNORUNT_FAMILY = BLOCKS.register(PokeIDs.POKEDOLL_SNORUNT_FAMILY,
			() -> new PokedollBlock<>(() -> PokedollSnoruntFamilyBlockEntity.class));
    public static final DeferredHolder<Block, Block> POKEDOLL_SHINY_SNORUNT_FAMILY = BLOCKS.register(PokeIDs.POKEDOLL_SHINY_SNORUNT_FAMILY,
			() -> new PokedollBlock<>(() -> PokedollShinySnoruntFamilyBlockEntity.class));

    public static final DeferredHolder<Block, Block> POKEDOLL_SKIBIDI_MEWLET = BLOCKS.register(PokeIDs.POKEDOLL_SKIBIDI_MEWLET,
			() -> new PokedollBlock<>(() -> PokedollSkibidiMewletBlockEntity.class));

    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SKIBIDI_MEWLET = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SKIBIDI_MEWLET,
			() -> new PokedollBlock<>(() -> PokedollGiganticSkibidiMewletBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_TREECKO = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_TREECKO,
			() -> new PokedollBlock<>(() -> PokedollGiganticTreeckoBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_TREECKO = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_TREECKO,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyTreeckoBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SPHEAL = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SPHEAL,
			() -> new PokedollBlock<>(() -> PokedollGiganticSphealBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_SPHEAL = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SPHEAL,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinySphealBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SNORUNT = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SNORUNT,
			() -> new PokedollBlock<>(() -> PokedollGiganticSnoruntBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SNORUNT_FAMILY = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SNORUNT_FAMILY,
			() -> new PokedollBlock<>(() -> PokedollGiganticSnoruntFamilyBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_SNORUNT_FAMILY = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SNORUNT_FAMILY,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinySnoruntFamilyBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_SNORUNT = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SNORUNT,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinySnoruntBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_RIOLU = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_RIOLU,
			() -> new PokedollBlock<>(() -> PokedollGiganticRioluBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_RIOLU = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_RIOLU,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyRioluBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_PILOSWINE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_PILOSWINE,
			() -> new PokedollBlock<>(() -> PokedollGiganticPiloswineBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_PILOSWINE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_PILOSWINE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyPiloswineBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_EISCUE_NOICE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_EISCUE_NOICE,
			() -> new PokedollBlock<>(() -> PokedollGiganticNoiceBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_EISCUE_NOICE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_EISCUE_NOICE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyNoiceBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_LUVDISC = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_LUVDISC,
			() -> new PokedollBlock<>(() -> PokedollGiganticLuvdiscBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_LUVDISC = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_LUVDISC,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyLuvdiscBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_EISCUE_HEAD_PILE = BLOCKS.register(PokeIDs.GIGANTIC_EISCUE_HEAD_PILE,
			() -> new PokedollBlock<>(() -> PokedollGiganticHeadpileBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_EISCUE_SHINY_HEAD_PILE = BLOCKS.register(PokeIDs.GIGANTIC_EISCUE_SHINY_HEAD_PILE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyHeadpileBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_GLALIE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_GLALIE,
			() -> new PokedollBlock<>(() -> PokedollGiganticGlalieBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_GLALIE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_GLALIE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyGlalieBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_FROSLASS = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_FROSLASS,
			() -> new PokedollBlock<>(() -> PokedollGiganticFroslassBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_FROSLASS = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_FROSLASS,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyFroslassBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_FRIGIBAX = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_FRIGIBAX,
			() -> new PokedollBlock<>(() -> PokedollGiganticFrigibaxBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_FRIGIBAX = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_FRIGIBAX,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyFrigibaxBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_EISCUE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_EISCUE,
			() -> new PokedollBlock<>(() -> PokedollGiganticEiscueBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_EISCUE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_EISCUE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyEiscueBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_DELIBIRD = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_DELIBIRD,
			() -> new PokedollBlock<>(() -> PokedollGiganticDelibirdBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_DELIBIRD = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_DELIBIRD,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyDelibirdBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_CUBCHOO = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_CUBCHOO,
			() -> new PokedollBlock<>(() -> PokedollGiganticCubchooBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_CUBCHOO = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CUBCHOO,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyCubchooBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_CUBCHOO_ANIMATED = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_ANIMATED_CUBCHOO,
			() -> new PokedollBlock<>(() -> PokedollGiganticAnimatedCubchooBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_CUBCHOO_ANIMATED = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_ANIMATED_CUBCHOO,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyAnimatedCubchooBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_CETODDLE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_CETODDLE,
			() -> new PokedollBlock<>(() -> PokedollGiganticCetoddleBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_CETODDLE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CETODDLE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyCetoddleBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_BEARTIC = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_BEARTIC,
			() -> new PokedollBlock<>(() -> PokedollGiganticBearticBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_BEARTIC = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_BEARTIC,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyBearticBlockEntity.class));
	public static final DeferredHolder<Block, Block> EISCUE_HEAD_PILE = BLOCKS.register(PokeIDs.EISCUE_HEAD_PILE,
			() -> new PokedollBlock<>(() -> EiscueHeadpileBlockEntity.class));
	public static final DeferredHolder<Block, Block> EISCUE_SHINY_HEAD_PILE = BLOCKS.register(PokeIDs.EISCUE_SHINY_HEAD_PILE,
			() -> new PokedollBlock<>(() -> EiscueShinyHeadpileBlockEntity.class));

    public static final DeferredHolder<Block, Block> FIGURINE_MIK_03 = BLOCKS.register(PokeIDs.MIK_03_FIGURINE,
			() -> new PokedollBlock<>(Shapes.FIGURINE_SHAPE, () -> PokedollMik03FigurineBlockEntity.class));

    public static final DeferredHolder<Block, Block> FIGURINE_POHELLO = BLOCKS.register(PokeIDs.POHELLO_FIGURINE,
			() -> new PokedollBlock<>(Shapes.FIGURINE_SHAPE, () -> PokedollPohelloFigurineBlockEntity.class));

    public static final DeferredHolder<Block, Block> FIGURINE_CHEEZYGRATE = BLOCKS.register(PokeIDs.FIGURINE_CHEEZYGRATE,
			() -> new PokedollBlock<>(Shapes.FIGURINE_SHAPE, () -> PokedollCheezygrateFigurineBlockEntity.class));

    public static final DeferredHolder<Block, Block> FIGURINE_EXHS = BLOCKS.register(PokeIDs.FIGURINE_EXHS,
			() -> new PokedollBlock<>(Shapes.FIGURINE_SHAPE, () -> PokedollExhsFigurineBlockEntity.class));

    public static final DeferredHolder<Block, Block> FIGURINE___MORPH = BLOCKS.register(PokeIDs.FIGURINE___MORPH,
			() -> new PokedollBlock<>(Shapes.FIGURINE_SHAPE, () -> PokedollMorphFigurineBlockEntity.class));

    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_ROWLET = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_ROWLET,
			() -> new PokedollBlock<>(() -> PokedollGiganticRowletBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_ROWLET = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_ROWLET,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyRowletBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_MIMIKYU = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_MIMIKYU,
			() -> new PokedollBlock<>(() -> PokedollGiganticMimikyuBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_MIMIKYU = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_MIMIKYU,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyMimikyuBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_BELLOSSOM = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_BELLOSSOM,
			() -> new PokedollBlock<>(() -> PokedollGiganticBellossomBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_BELLOSSOM = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_BELLOSSOM,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyBellossomBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_TREVENANT = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_TREVENANT,
			() -> new PokedollBlock<>(() -> PokedollGiganticTrevenantBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_TREVENANT = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_TREVENANT,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyTrevenantBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_PUMPKABOO = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_PUMPKABOO,
			() -> new PokedollBlock<>(() -> PokedollGiganticPumpkabooBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_PUMPKABOO = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_PUMPKABOO,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyPumpkabooBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_PHANTUMP = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_PHANTUMP,
			() -> new PokedollBlock<>(() -> PokedollGiganticPhantumpBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_PHANTUMP = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_PHANTUMP,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyPhantumpBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_MARSHADOW = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_MARSHADOW,
			() -> new PokedollBlock<>(() -> PokedollGiganticMarshadowBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_MARSHADOW = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_MARSHADOW,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyMarshadowBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_MARSHADOW_ZENITH = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_MARSHADOW_ZENITH,
			() -> new PokedollBlock<>(() -> PokedollGiganticMarshadowZenithBlockEntity.class));
    public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_MARSHADOW_ZENITH = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_MARSHADOW_ZENITH,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyMarshadowZenithBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_WAILORD = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_WAILORD,
			() -> new PokedollBlock<>(() -> PokedollGiganticWailordBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_WAILORD = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_WAILORD,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyWailordBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_WAILMER = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_WAILMER,
			() -> new PokedollBlock<>(() -> PokedollGiganticWailmerBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_WAILMER = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_WAILMER,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyWailmerBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_TROPIUS = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_TROPIUS,
			() -> new PokedollBlock<>(() -> PokedollGiganticTropiusBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_TROPIUS = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_TROPIUS,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyTropiusBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHELLDER = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHELLDER,
			() -> new PokedollBlock<>(() -> PokedollGiganticShellderBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_SHELLDER = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SHELLDER,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyShellderBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_KYOGRE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_KYOGRE,
			() -> new PokedollBlock<>(() -> PokedollGiganticKyogreBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_KYOGRE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_KYOGRE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyKyogreBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_CLOYSTER = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_CLOYSTER,
			() -> new PokedollBlock<>(() -> PokedollGiganticCloysterBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_CLOYSTER = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CLOYSTER,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyCloysterBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SANDYGAST = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SANDYGAST,
			() -> new PokedollBlock<>(() -> PokedollGiganticSandygastBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_SANDYGAST = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SANDYGAST,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinySandygastBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_PALOSSAND = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_PALOSSAND,
			() -> new PokedollBlock<>(() -> PokedollGiganticPalossandBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_PALOSSAND = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_PALOSSAND,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyPalossandBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_GHOLDENGO = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_GHOLDENGO,
			() -> new PokedollBlock<>(() -> PokedollGiganticGholdengoBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_GHOLDENGO = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_GHOLDENGO,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyGholdengoBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_NETHERITE_GHOLDENGO = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_NETHERITE_GHOLDENGO,
			() -> new PokedollBlock<>(() -> PokedollGiganticNetheriteGholdengoBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_NETHERITE_GHOLDENGO = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_NETHERITE_GHOLDENGO,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyNetheriteGholdengoBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_EEVEE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_EEVEE,
			() -> new PokedollBlock<>(() -> PokedollGiganticEeveeBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_EEVEE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_EEVEE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyEeveeBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_STONJOURNER = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_STONJOURNER,
			() -> new PokedollBlock<>(() -> PokedollGiganticStonjournerBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_STONJOURNER = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_STONJOURNER,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyStonjournerBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_ROOKIDEE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_ROOKIDEE,
			() -> new PokedollBlock<>(() -> PokedollGiganticRookideeBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_ROOKIDEE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_ROOKIDEE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyRookideeBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_GENGAR = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_GENGAR,
			() -> new PokedollBlock<>(() -> PokedollGiganticGengarBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_GENGAR = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_GENGAR,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyGengarBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_GASTLY = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_GASTLY,
			() -> new PokedollBlock<>(() -> PokedollGiganticGastlyBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_GASTLY = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_GASTLY,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyGastlyBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_DRIFLOON = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_DRIFLOON,
			() -> new PokedollBlock<>(() -> PokedollGiganticDrifloonBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_DRIFLOON = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_DRIFLOON,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyDrifloonBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_CORVISQUIRE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_CORVISQUIRE,
			() -> new PokedollBlock<>(() -> PokedollGiganticCorvisquireBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_CORVISQUIRE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CORVISQUIRE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyCorvisquireBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_CORVIKNIGHT = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_CORVIKNIGHT,
			() -> new PokedollBlock<>(() -> PokedollGiganticCorviknightBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_CORVIKNIGHT = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CORVIKNIGHT,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyCorviknightBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_WOOPER = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_WOOPER,
			() -> new PokedollBlock<>(() -> PokedollGiganticWooperBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_WOOPER = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_WOOPER,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyWooperBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_WASHING_MACHINE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_WASHING_MACHINE,
			() -> new WashingMachinePokedollBlock<>(() -> PokedollGiganticWashingMachineBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_WARTORTLE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_WARTORTLE,
			() -> new PokedollBlock<>(() -> PokedollGiganticWartortleBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_WARTORTLE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_WARTORTLE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyWartortleBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_VENUSAUR = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_VENUSAUR,
			() -> new PokedollBlock<>(() -> PokedollGiganticVenusaurBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_VENUSAUR = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_VENUSAUR,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyVenusaurBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SWINUB = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SWINUB,
			() -> new PokedollBlock<>(() -> PokedollGiganticSwinubBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_SWINUB = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SWINUB,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinySwinubBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SQUIRTLE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SQUIRTLE,
			() -> new PokedollBlock<>(() -> PokedollGiganticSquirtleBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_SQUIRTLE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SQUIRTLE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinySquirtleBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SNORLAX = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SNORLAX,
			() -> new PokedollBlock<>(() -> PokedollGiganticSnorlaxBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_SNORLAX = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SNORLAX,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinySnorlaxBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SMOLIV = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SMOLIV,
			() -> new PokedollBlock<>(() -> PokedollGiganticSmolivBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_SMOLIV = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SMOLIV,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinySmolivBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SENTRET = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SENTRET,
			() -> new PokedollBlock<>(() -> PokedollGiganticSentretBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_SENTRET = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SENTRET,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinySentretBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SABLEYE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SABLEYE,
			() -> new PokedollBlock<>(() -> PokedollGiganticSableyeBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_SABLEYE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SABLEYE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinySableyeBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_RELLOR = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_RELLOR,
			() -> new PokedollBlock<>(() -> PokedollGiganticRellorBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_RELLOR = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_RELLOR,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyRellorBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_RABSCA = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_RABSCA,
			() -> new PokedollBlock<>(() -> PokedollGiganticRabscaBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_RABSCA = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_RABSCA,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyRabscaBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_QUAGSIRE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_QUAGSIRE,
			() -> new PokedollBlock<>(() -> PokedollGiganticQuagsireBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_QUAGSIRE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_QUAGSIRE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyQuagsireBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_MUNCHLAX = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_MUNCHLAX,
			() -> new PokedollBlock<>(() -> PokedollGiganticMunchlaxBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_MUNCHLAX = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_MUNCHLAX,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyMunchlaxBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_MAREEP = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_MAREEP,
			() -> new PokedollBlock<>(() -> PokedollGiganticMareepBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_MAREEP = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_MAREEP,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyMareepBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_LICKITUNG = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_LICKITUNG,
			() -> new PokedollBlock<>(() -> PokedollGiganticLickitungBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_LICKITUNG = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_LICKITUNG,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyLickitungBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_IVYSAUR = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_IVYSAUR,
			() -> new PokedollBlock<>(() -> PokedollGiganticIvysaurBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_IVYSAUR = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_IVYSAUR,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyIvysaurBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_HAPPINY = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_HAPPINY,
			() -> new PokedollBlock<>(() -> PokedollGiganticHappinyBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_HAPPINY = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_HAPPINY,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyHappinyBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_FURRET = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_FURRET,
			() -> new PokedollBlock<>(() -> PokedollGiganticFurretBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_FURRET = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_FURRET,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyFurretBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_FLAAFFY = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_FLAAFFY,
			() -> new PokedollBlock<>(() -> PokedollGiganticFlaaffyBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_FLAAFFY = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_FLAAFFY,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyFlaaffyBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_DOLLIV = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_DOLLIV,
			() -> new PokedollBlock<>(() -> PokedollGiganticDollivBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_DOLLIV = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_DOLLIV,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyDollivBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_CHARMANDER = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_CHARMANDER,
			() -> new PokedollBlock<>(() -> PokedollGiganticCharmanderBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_CHARMANDER = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CHARMANDER,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyCharmanderBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_CALYREX = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_CALYREX,
			() -> new PokedollBlock<>(() -> PokedollGiganticCalyrexBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_CALYREX_ANIMATED = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_CALYREX_ANIMATED,
			() -> new PokedollBlock<>(() -> PokedollGiganticCalyrexAnimatedBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_CALYREX = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CALYREX,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyCalyrexBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_CALYREX_ANIMATED = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CALYREX_ANIMATED,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyCalyrexAnimatedBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_BULBASAUR = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_BULBASAUR,
			() -> new PokedollBlock<>(() -> PokedollGiganticBulbasaurBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_BULBASAUR_POSED = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_BULBASAUR_POSED,
			() -> new PokedollBlock<>(() -> PokedollGiganticBulbasaurPosedBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_BULBASAUR = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_BULBASAUR,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyBulbasaurBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_BULBASAUR_POSED = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_BULBASAUR_POSED,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyBulbasaurPosedBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_BLASTOISE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_BLASTOISE,
			() -> new PokedollBlock<>(() -> PokedollGiganticBlastoiseBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_BLASTOISE = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_BLASTOISE,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyBlastoiseBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_ARBOLIVA = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_ARBOLIVA,
			() -> new PokedollBlock<>(() -> PokedollGiganticArbolivaBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_ARBOLIVA = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_ARBOLIVA,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyArbolivaBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_AMPHAROS = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_AMPHAROS,
			() -> new PokedollBlock<>(() -> PokedollGiganticAmpharosBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_AMPHAROS = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_AMPHAROS,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyAmpharosBlockEntity.class));

	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_ABSOL = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_ABSOL,
			() -> new PokedollBlock<>(() -> PokedollGiganticAbsolBlockEntity.class));
	public static final DeferredHolder<Block, Block> GIGANTIC_POKEDOLL_SHINY_ABSOL = BLOCKS.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_ABSOL,
			() -> new PokedollBlock<>(() -> PokedollGiganticShinyAbsolBlockEntity.class));
	public static final DeferredHolder<Block, Block> A09ROBERT_FIGURINE = BLOCKS.register(PokeIDs.A09ROBERT_FIGURINE,
			() -> new PokedollBlock<>(Shapes.FIGURINE_SHAPE, () -> A09RobertFigurineBlockEntity.class));
	public static final DeferredHolder<Block, Block> RED_COMMUNISM_FIGURINE = BLOCKS.register(PokeIDs.RED_COMMUNISM_FIGURINE,
			() -> new PokedollBlock<>(Shapes.FIGURINE_SHAPE, () -> RedCommunismFigurineBlockEntity.class));
	public static final DeferredHolder<Block, Block> TROPSIC0_FIGURINE = BLOCKS.register(PokeIDs.TROPSIC0_FIGURINE,
			() -> new PokedollBlock<>(Shapes.FIGURINE_SHAPE, () -> Tropsic0FigurineBlockEntity.class));

	@SuppressWarnings("unchecked")
	public static Block getGiganticPokedollBlock(String pokemonName) {
		try {
			// Get the field corresponding to the gigantic Pokedoll block
			String fieldName = "GIGANTIC_POKEDOLL_" + pokemonName.toUpperCase();
			System.out.println("Looking for field " + fieldName + " in ModBlocks");
			Field field = ModBlocks.class.getDeclaredField(fieldName);
			field.setAccessible(true);
			DeferredHolder<Block, Block> holder = (DeferredHolder<Block, Block>) field.get(null);
			return holder.get();
		} catch (NoSuchFieldException | IllegalAccessException e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to get gigantic Pokedoll block for " + pokemonName);
		}
	}

	@SuppressWarnings("unchecked")
	public static List<Block> getAllDollBlocks(boolean includeGigantics) {
		List<Block> blocks = new ArrayList<>();
		for (Field field : ModBlocks.class.getDeclaredFields()) {
			if (DeferredHolder.class.isAssignableFrom(field.getType())) {
				if (!includeGigantics && field.getName().startsWith("GIGANTIC_")) continue;
				try {
					DeferredHolder<Block, Block> holder = (DeferredHolder<Block, Block>) field.get(null);
					blocks.add(holder.get());
				} catch (IllegalAccessException e) {
					e.printStackTrace();
				}
			}
		}
		return blocks;
	}

	public static void register(IEventBus modEventBus) {
		BLOCKS.register(modEventBus);
		Pokeblocks.LOGGER.info("Registering ModBlocks for " + Pokeblocks.MOD_ID);
	}

}
