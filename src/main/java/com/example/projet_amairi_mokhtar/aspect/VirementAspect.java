package com.example.projet_amairi_mokhtar.aspect;

import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.CompteJpaEntity;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.CompteCourantJpaEntity;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.repository.CompteJpaRepository;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class VirementAspect {

    private static final Logger logger = LoggerFactory.getLogger("VirementLogger");
    private final CompteJpaRepository compteJpaRepository;

    public VirementAspect(CompteJpaRepository compteJpaRepository) {
        this.compteJpaRepository = compteJpaRepository;
    }


    @AfterReturning(pointcut = "execution(* com.example.projet_amairi_mokhtar.domain.port.in.EffectuerVirementUseCase.effectuerVirement(..)) && args(idSource, idDest, montant)", argNames = "idSource,idDest,montant")
    public void logVirement(Long idSource, Long idDest, double montant) {

        CompteJpaEntity source = compteJpaRepository.findById(idSource).orElse(null);
        CompteJpaEntity dest = compteJpaRepository.findById(idDest).orElse(null);

        if (source != null && dest != null) {
            String typeSource = (source instanceof CompteCourantJpaEntity) ? "COURANT" : "EPARGNE";
            String typeDest = (dest instanceof CompteCourantJpaEntity) ? "COURANT" : "EPARGNE";

            String logMessage = String.format(
                    "VIREMENT EXECUTE | Date: %s | Montant: %.2f | " +
                            "SOURCE [ID: %d, Num: %s, Type: %s] -> " +
                            "DESTINATION [ID: %d, Num: %s, Type: %s]",
                    LocalDateTime.now(),
                    montant,
                    idSource, source.getNumeroCompte(), typeSource,
                    idDest, dest.getNumeroCompte(), typeDest
            );

            logger.info(logMessage);
        }
    }
}