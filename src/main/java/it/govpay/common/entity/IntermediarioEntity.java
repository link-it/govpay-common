/*
 * GovPay - Porta di Accesso al Nodo dei Pagamenti SPC
 * http://www.gov4j.it/govpay
 *
 * Copyright (c) 2014-2026 Link.it srl (http://www.link.it).
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License version 3, as published by
 * the Free Software Foundation.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package it.govpay.common.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "intermediari")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IntermediarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cod_intermediario", nullable = false, unique = true, length = 35)
    private String codIntermediario;

    @Column(name = "cod_connettore_pdd", length = 35)
    private String codConnettorePdd;

    @Column(name = "cod_connettore_recupero_rt", length = 35)
    private String codConnettoreRecuperoRt;

    @Column(name = "cod_connettore_aca", length = 35)
    private String codConnettoreAca;

    @Column(name = "cod_connettore_gpd", length = 35)
    private String codConnettoreGpd;

    @Column(name = "cod_connettore_fr", length = 35)
    private String codConnettoreFr;

    @Column(name = "cod_connettore_backoffice_ec", length = 35)
    private String codConnettoreBackofficeEc;

    @Column(name = "denominazione", length = 255)
    private String denominazione;

    @Column(name = "principal", length = 4000)
    private String principal;

    @Column(name = "principal_originale", length = 4000)
    private String principalOriginale;

    @Column(name = "abilitato", nullable = false)
    private Boolean abilitato;

    /**
     * Password (hash SHA-512 crypt, come {@code utenze.password}) con cui l'intermediario si
     * autentica in BASIC sul canale Nodo di govpay-pafornode-api. Solo per simulazione,
     * sviluppo e collaudo; null negli altri casi. Esclusa da {@code toString} per non finire
     * nei log.
     */
    @ToString.Exclude
    @Column(name = "password", length = 255)
    private String password;
}
